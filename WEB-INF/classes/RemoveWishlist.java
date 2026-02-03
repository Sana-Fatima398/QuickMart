import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class RemoveWishlist extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{			
			
			HttpSession session = request.getSession(false);
			if(session != null){
				String itemid = request.getParameter("itemid");
				String userid = (String) session.getAttribute("userid");
				
				
				ClassDAO x = new ClassDAO();
				int result = x.removefromWishlist(itemid, userid);
				
				
				PrintWriter  out = response.getWriter();
				
				if(result >= 1){
					out.println("<html><head></head><body><h1>Removed from Wishlist</h1>");
					out.println("<h2><a href=\"/project/Wishlist\" style=\"margin:10px;\">Back</a></h2></body></html>");
				}
				else{
					out.println("<html><head></head><body><h1>Failed to remove from wishlist</h1><br><h2><a href=\"/project/Wishlist\">back</a></h2></body></html>");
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