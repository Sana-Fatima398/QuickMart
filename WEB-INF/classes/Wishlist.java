import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class Wishlist extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
		
			HttpSession session = request.getSession(false);
			
			if(session != null){
				
				String uid = (String) session.getAttribute("userid");
				
				ClassDAO wishlistDAO = new ClassDAO();
				ArrayList<Items> wishlist = wishlistDAO.viewWishlist(uid);
				
				PrintWriter  out = response.getWriter();
				
				out.println("<html><head><title>Wishlist</title><style>td,th{ padding-right: 60px;padding-left:60px;padding-top: 10px;padding-bottom: 10px;border: 1px solid black;}</style></head><body>");
				out.println("<h1>Wishlist</h1>");
				out.println("<h3><a href=\"http://localhost:8080/project/Home\">Back</a></h3>");
				
				if(wishlist.size() != 0){
					out.println("<table style=\"margin:auto;\"><tr><th>id</th><th>Name</th><th>Decription</th><th>Price</th></tr>");
					
					for(int i = 0; i < wishlist.size(); i++){
						out.println("<tr>");
						out.println("<form action=\"RemoveWishlist\" method=\"post\">");

						out.println("<input type=\"hidden\" name=\"itemid\" value=\""+wishlist.get(i).id+"\">");
						out.println("<td>"+wishlist.get(i).id+"</td>");
						out.println("<td>"+wishlist.get(i).name+"</td>");
						out.println("<td>"+wishlist.get(i).description+"</td>");
						out.println("<td>"+wishlist.get(i).price+"</td>");
						
						out.println("<td style=\"border:none;\"><input type=\"submit\" name=\"action\" value=\"Remove from Wishlist\"></td>");
						
						out.println("</form></tr>");
						
					}
					out.println("</table><br>");
				}
				else{
					out.println("<h3>Your Wishlist is empty!</h3>");
				}
				out.println("</body></html>");
				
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