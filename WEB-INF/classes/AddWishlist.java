import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class AddWishlist extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			HttpSession session = request.getSession(false);
			if(session != null){
				String itemid = request.getParameter("itemid");
				String userid = (String) session.getAttribute("userid");
				
				ClassDAO x = new ClassDAO();
				int result = x.addtoWishlist(itemid, userid);
				
				PrintWriter  out = response.getWriter();
				
				if(result == 1){
					out.println("<html><head></head><body><h1>Added in Wishlist</h1>");
					out.println("<h2><a href=\"/project/Wishlist\" style=\"margin:10px;\">View Wishlist</a></body></html><br><a href=\"/project/Home\" style=\"margin:10px;\">back</a></h2></body></html>");
				}
				else{
					out.println("<html><head></head><body><h2>Failed to add in wishlist<br><a href=\"/project/Home\">back</a></h2></body></html>");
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