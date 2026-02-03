import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class Home extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{	
			PrintWriter  out = response.getWriter();	
			HttpSession session = request.getSession(false);
			if(session == null){
				out.println("<html><body><h2>Log In to continue<br><a href=\"/project/LogIn.html\">Login</a></h2></body></html>");
			}
			else{
				out.println("<html><head><title>Home</title></head>");
				out.println("<style>a{margin: 15px;}td,th{ padding-right: 40px;padding-left:40px;padding-top: 8px;padding-bottom: 8px;border: 1px solid black;}</style>");
				out.println("<body><header><h1>Shopping Website</h1></header>");
				out.println("<div><h1><a href=\"/project/Search.html\">Search</a><a href=\"/project/Wishlist\">Wishlist</a>");
				out.println("<a href=\"/project/ViewCart\">View Cart</a><a href=\"/project/TrackOrder\">Track Orders</a>");
				out.println("<a href=\"/project/LogOut\">Logout</a></h1></div><hr><br>");
				
				
				ClassDAO display = new ClassDAO();
				ArrayList<Items> items = display.getHomepage();
				
				if(items.size() != 0){
					out.println("<br><table style=\"border-spacing: 8px;border: 1px solid black; margin:auto;\">");
					out.println("<tr><th>id</th><th>Name</th><th>Decription</th><th>Price</th></tr>");
					
					for(int i = 0; i < items.size(); i++){
						out.println("<tr>");
						out.println("<form action=\"ReqFwd\" method=\"post\">");
						out.println("<td>"+items.get(i).id+"</td>");
						out.println("<input type=\"hidden\" name=\"itemid\" value=\""+items.get(i).id+"\">");
						
						out.println("<td>"+items.get(i).name+"</td>");
						out.println("<input type=\"hidden\" name=\"itemname\" value=\""+items.get(i).name+"\">");
						
						out.println("<td>"+items.get(i).description+"</td>");
						out.println("<input type=\"hidden\" name=\"desc\" value=\""+items.get(i).description+"\">");
						
						out.println("<td>"+items.get(i).price+"</td>");
						out.println("<input type=\"hidden\" name=\"price\" value=\""+items.get(i).price+"\">");
						
						out.println("<td style=\"border:none;padding:10px;\"><input type=\"submit\" name=\"action\" value=\"Add to cart\"></td>");
						out.println("<td style=\"border:none;padding:10px;\"><input type=\"submit\" name=\"action\" value=\"Remove from cart\"></td>");
						out.println("<td style=\"border:none;padding:10px;\"><input type=\"submit\" name=\"action\" value=\"Add to Wishlist\"></td>");
						out.println("</form></tr>");
						
					}
					
					out.println("</table>");
				}
				else{
					out.println("<h2>Inventoy is empty at this time.<h2>");
				}
				
				out.println("</body></html>");
			}
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}