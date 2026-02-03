import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class CreateOrder extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			 HttpSession session = request.getSession(false);
			 
			 if(session != null){
				 			
					String address = request.getParameter("address");
					String id = (String)session.getAttribute("userid");
					int bill = (int) session.getAttribute("bill");
					ArrayList<Items> list = (ArrayList<Items>) session.getAttribute("cartitems");
					
				
					
					StringBuilder orderdescription = new StringBuilder("Details are:");
					StringBuilder s = new StringBuilder("");
						

					for(int i = 0; i < list.size(); i++){
						orderdescription.append(" "+(i+1));
						orderdescription.append(". "+list.get(i).id);
						orderdescription.append(" "+list.get(i).name);
						orderdescription.append(" "+list.get(i).description);
						orderdescription.append(" "+list.get(i).price);
						orderdescription.append("\n");
						if(list.size()-1 != i){
							s.append("\""+list.get(i).id+"\",");
						}
						else{
							s.append("\""+list.get(i).id+"\"");
						}
					}
					
				
					ClassDAO order = new ClassDAO();
					int result = order.createOrder(orderdescription, bill, address, id, s);
					PrintWriter out = response.getWriter();
					if(result == -1){
						out.println("<html><head></head><body><h1>Order cant be purchaed as it is out of stock<h1><br><a href=\"/project/Home\">Home</a></body></html>");
					}
					else if(result == 1){
						list.clear();
						session.setAttribute("cartitems", list);
						out.println("<html><head></head><body><h1>Order Added Successfully<h1><br><a href=\"/project/Home\">Home</a></body></html>");
					}
					
					else{
						out.println("<html><head></head><body><h2>Failed to make the order</h2></body></html>");
					}
							
			 }
			 else{
				 response.sendRedirect("/project/LogIn.html");
			 }
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}