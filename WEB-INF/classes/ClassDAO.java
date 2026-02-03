import java.sql.*; 
import java.util.*;

public class ClassDAO { 
	public Connection con;
	public 	Statement statement;
	
	public ClassDAO(){
		try{
			Class.forName("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://127.0.0.1/web_project";
			con = DriverManager.getConnection(url, "root", "root");
		}
		catch(Exception ex){ 
			System.out.println(ex); 
		} 
	}
	
	public int addItem(String name, String desc, String price, String quantity){  
		int result = 0;
		 try{
		
			String query = "INSERT INTO items(itemname,description,price,quantity)VALUES('"+name+"','"+desc+"','"+price+"','"+quantity+"');";		 
			statement = con.createStatement();
			result = statement.executeUpdate(query);
					
			con.close(); 
					}
		catch(Exception ex){ 
			System.out.println(ex); 
		} 
		

		return result; 
 }
 
	public int deleteItem(String id){
		int result = 0;
		try{
			String query = "DELETE FROM items WHERE ItemId="+id+";"; 
			statement = con.createStatement();
			result = statement.executeUpdate(query);
			con.close(); 
		}
		catch(Exception ex){ 
			System.out.println(ex); 
		} 
		return result;
	}
	
	public int updateItem(String id, String name, String desc, String price, String quantity){
		int result = 0;
		try{
			String query = "UPDATE items SET ItemName = '"+name+"' , Description = '"+desc+"',Price = '"+price+"' , Quantity = '"+quantity+"' WHERE ItemId = '"+id+"';";		 
			statement = con.createStatement();
		
			result = statement.executeUpdate(query);
			con.close(); 
		}
		catch(Exception ex){ 
			System.out.println(ex); 
		} 
		return result;
			
	}
	
	public ArrayList<Items> searchItem(String desc){
		ArrayList<Items> items = new ArrayList<Items>();
		try{

			String query = "select * from items where (Description like '%"+desc+"%') OR (ItemName like '%"+desc+"%');";
			
			statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
			
			while(result.next()){
				
				String id = result.getString("ItemID");
				String name = result.getString("ItemName");
				String description =  result.getString("Description");
				String price = result.getString("Price");
				items.add(new Items(id, name, description, price));
			}
			
			con.close(); 
		}
			catch(Exception ex){ 
			System.out.println(ex); 
		}	
			
		return items;
	} 
	
	public ArrayList<Orders> getOrder(){ 

		ArrayList<Orders> orders = new ArrayList<Orders>();
		try{
			String query = "select orderid, orderdescription, bill, address, status, customerid from orders;";
						
						
			Statement statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
			
		
			while(result.next()){
				String oid = result.getString("orderid");
				String odesc = result.getString("orderdescription");
				String bill = result.getString("bill");
				String status = result.getString("status");
				String address = result.getString("address");
				String custId = result.getString("customerid");
				
				orders.add(new Orders(oid, odesc, bill, address, status, custId));
			}
			
			con.close();
		}	
		catch(Exception ex){ 
			System.out.println(ex); 
		}	
			
		
		return orders;
    }
	
	public int changeOrderStatus(String oid, String status){
		int result = 0;
		try{
			String query = "UPDATE orders SET status = '"+status+"' WHERE orderid = "+oid+";";
	 
			statement = con.createStatement();
			result = statement.executeUpdate(query);
			con.close();
		}
		catch(Exception ex){ 
		System.out.println(ex); 
	    }
		return result;
	}
	
	public int addtoWishlist(String itemid, String userid){
		int result = 0;
		try{
			String query = "INSERT INTO wishlist(userid,itemid)VALUES('"+userid+"','"+itemid+"');";
		
			statement = con.createStatement();
			result = statement.executeUpdate(query);
			con.close();
		}
		catch(Exception ex){ 
		System.out.println(ex); 
	    }
		return result;
	}
	
	public int removefromWishlist(String itemid, String userid){
		int result = 0;
		try{
			String query = "DELETE FROM wishlist WHERE userid = '"+userid+"' AND itemid='"+itemid+"';"; 
			statement = con.createStatement();
			result = statement.executeUpdate(query);
			con.close();
		}
		catch(Exception ex){ 
		System.out.println(ex); 
	    }
		return result;
	}
	
	public ArrayList<Items> viewWishlist(String uid){
		ArrayList<Items> list = new ArrayList<Items>();
		try{
			String query = "SELECT t2.ItemId, t2.ItemName, t2.Description, t2.Price FROM wishlist AS t1 INNER JOIN items AS t2 ON t1.itemid = t2.ItemId AND t1.userid = '"+uid+"';";
				
			statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
		
			
			while(result.next()){
				String id = result.getString("ItemId");
				String iname = result.getString("ItemName");
				String desc = result.getString("Description");
				String pri = result.getString("Price");
				
				list.add(new Items(id, iname, desc, pri));
				
			}
			con.close(); 		
		}
		catch(Exception ex){ 
		System.out.println(ex); 
	    }
		return list;
	}
	
	public int changeQuantity(StringBuilder s){
		int result = 0;
		try{
			String query = "UPDATE items SET Quantity = Quantity - 1 WHERE ItemId IN ("+s+") AND Quantity > 0;"; 
			statement = con.createStatement();
			result = statement.executeUpdate(query);
		}
		catch(Exception e){
			System.out.println(e);
		}
		return result;				
	}
	
	public int createOrder(StringBuilder orderdescription, int bill, String address, String id, StringBuilder s){
		int result = 0;
		try{
			if(changeQuantity(s) >= 1){
				String query = "INSERT INTO orders(orderdescription,bill,address, status ,customerid, sellerid)VALUES('"+orderdescription+"','"+bill+"','"+address+"','accepted','"+id+"','admin');";
				statement = con.createStatement();
				result = statement.executeUpdate(query);
				con.close(); 
			}
			else{
				return -1;
			}		
		}
		catch(Exception e){
			System.out.println(e);
		}
		return result;		
	}
	
	public Users getCheckoutData(String id){
		Users user = null;
		try{
			String query="Select * from users where Id='"+id+"';";
			statement = con.createStatement();
			
			ResultSet result = statement.executeQuery(query);
		
			if(result.next()){
				String name = result.getString("Name");
				String email = result.getString("Email");
				String phone = result.getString("Phone");
				user = new Users(name, email, phone);
			}
			con.close(); 	
		}
		catch(Exception e){
			System.out.println(e);
		}
		
		return user;
	}
	
	public ArrayList<Orders> trackOrder(String id){
		ArrayList<Orders> order = new ArrayList<Orders>();
		try{
			
			String query = "select orderid, orderdescription, bill, address, status, customerid from orders where customerid='"+id+"';";
			statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
			
			while(result.next()){
				String orderId = result.getString("orderid");
				String orderDescription = result.getString("orderdescription"); 
				String bill = result.getString("bill");
				String address = result.getString("address");
				String status = result.getString("status");
				String customerId = result.getString("customerid");
				
				order.add(new Orders(orderId, orderDescription, bill, address, status, customerId));
			}
			con.close(); 
		}
		catch(Exception e){
			System.out.println(e);
		}
		
		return order;
	}
	
	public ArrayList<Items> getHomepage(){
		ArrayList<Items> items = new ArrayList<Items>();
		try{
			String query = "Select ItemId, ItemName, Description, Price from items;";
			statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
			
			while(result.next()){
				String id = result.getString("ItemId");
				String iname = result.getString("ItemName");
				String desc = result.getString("Description");
				String pri = result.getString("Price");
				items.add(new Items(id, iname, desc, pri));
			}
			con.close(); 
		}
			catch(Exception e){
			System.out.println(e);
		}
		
		return items;
	}
	
	public String getLoginInfo(String id, String pd){
		String type = null;
		try{
			String query = "select * from loginId where id='"+id+"' and password='"+pd+"';";

			statement = con.createStatement();
			ResultSet result = statement.executeQuery(query);
			
			if(result.next()){
				type =  new String(result.getString("type"));
			}
			con.close(); 
		}
		catch(Exception e){
			System.out.println(e);
		}
		
		return type;
	}
	
	public int signup(String name, int number, String email, String phone, String password, String type){
		int result = 0;
		try{
			String query, logQuery = "INSERT INTO loginId(id,password,type)VALUES('"+name+number+"','"+password+"','"+type+"');";
			
			if(type.equals("user")){
				query = "INSERT INTO users(name,email,phone,id)VALUES('"+name+"','"+email+"','"+phone+"','"+name+number+"');";
	
			}
			else{
				query = "INSERT INTO admin(name,email,phone,id)VALUES('"+name+"','"+email+"','"+phone+"','"+name+number+"');";
			}
			
			Statement statementIn, statementLog; 
			statementIn = con.createStatement();
			int result1 = statementIn.executeUpdate(query);
			
			statementLog = con.createStatement();
			int result2 = statementLog.executeUpdate(logQuery);
			
			if(result1 == 1 && result2 == 1){
				result = 1;
			}
			
			con.close(); 
		}
		catch(Exception e){
			System.out.println(e);
		}
		
		return result;	
	}
}