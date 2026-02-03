import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class ViewCart extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();
			
			 HttpSession session = request.getSession(false);
			 
			 if(session != null){
				 out.println("<html><head><title>Cart</title><style>td{ padding-right: 60px;padding-left:60px;padding-top: 10px;padding-bottom: 10px;}</style></head><body><h1>Cart:</h1>");
				 out.println("<h2><a href=\"http://localhost:8080/project/Home\">back</a></h2>");
				 ArrayList<Items> list = (ArrayList<Items>) session.getAttribute("cartitems");
				 
				 if(list == null){
					 out.println("<h2>You havn't logged in!<br><a href=\"/project/LogIn.html\">Login Page</a></h2><br>");
				 }

                 else{
					 if(list.size() == 0){
						 out.println("<h2>Your cart  is empty!!</h2>");
					 }
					 else{
						 out.println("<table>");
						 for(int i = 0; i < list.size(); i++){
							String id =list.get(i).id;
							String iname = list.get(i).name;
							String desc = list.get(i).description;
							String pri = list.get(i).price;
							
							out.println("<form action=\"RemoveCart\" method=\"post\">");
							out.println("<tr>");
							
							
							out.println("<td>"+id+"</td>");
						    out.println("<input type=\"hidden\" name=\"itemid\" value=\""+id+"\">");
							
							out.println("<td>"+iname+"</td>");
							out.println("<input type=\"hidden\" name=\"itemname\" value=\""+iname+"\">");
							
							out.println("<td>"+desc+"</td>");
							out.println("<input type=\"hidden\" name=\"desc\" value=\""+desc+"\">");
							
							out.println("<td>"+pri+"</td>");
							out.println("<input type=\"hidden\" name=\"price\" value=\""+pri+"\">");
							
							out.println("<td><input type=\"submit\" name=\"action\" value=\"Remove from cart\"></td>");
						
							out.println("</tr></form>");
							
						}
						out.println("</table>");
						out.println("<h2><a href=\"/project/CheckOut\">Checkout</a></h2><br></body></html>");
				     
			     }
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