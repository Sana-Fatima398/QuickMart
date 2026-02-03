import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class RemoveCart extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();
		
			String itemid = request.getParameter("itemid");
			String n = request.getParameter("itemname");
			String d = request.getParameter("desc");
			String p = request.getParameter("price");
			out.println("<html><body><h1>Remove Servelt<br></h1>");
			
			 HttpSession session = request.getSession(false);
			 boolean check = false;
			 
			 if(session != null){
				 
				 ArrayList<Items> list = (ArrayList<Items>) session.getAttribute("cartitems");
				 
				 if(list == null){ 
					 out.println("<h2>You havn't logged in!<br><a href=\"/project/LogIn.html\">Login Page</a></h2><br>");
                 }
				 else{
					if(list.size() == 0){
						out.println("<h2>Your cart is empty. Nothing can be removed</h2>");
					}
					else{	
    					for(int i = 0; i < list.size(); i++){						
							   if(itemid.equals(list.get(i).id)){
									out.println("<h2><br>"+list.get(i).id+": "+list.get(i).name+" "+list.get(i).description+" is removed<br></h2>");
									list.remove(i);
									check=true;
							   }
  					    }
						if(check == false){
							out.println("<h3>This item can't be removed as it is not added yet</h3>");
						}
					}
					
				}
				
				session.setAttribute("cartitems", list);
				
				out.println("<h2><a href=\"http://localhost:8080/project/Home\">back</a></h2></body></html>");
			
		   	}
				
				
			 
	           
			 else
			 {
				 response.sendRedirect("/project/LogIn.html");
			 }
			
			
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}