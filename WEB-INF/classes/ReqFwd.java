import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class ReqFwd extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();	
			
			String action = request.getParameter("action");
			
			RequestDispatcher rd;
			
			if(action.equals("Add to cart")){
				rd = request.getRequestDispatcher("/AddCart");
				rd.forward(request, response);
			}
			else if(action.equals("Remove from cart")){
				rd = request.getRequestDispatcher("/RemoveCart");
				rd.forward(request, response);
			}
			else if(action.equals("Add to Wishlist")){
				rd = request.getRequestDispatcher("/AddWishlist");
				rd.forward(request, response);
			}
			else{
			out.println("The request dispatcher has some issue");
			}
			
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}