import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class AddCart extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();
		
			String id = request.getParameter("itemid");
			String n = request.getParameter("itemname");
			String d = request.getParameter("desc");
			String p = request.getParameter("price");
			out.println("<html><body><h1>AddCart Servelt</h1>");
			
			 HttpSession session = request.getSession(false);
			 
			 if(session != null){
				 ArrayList<Items> list = (ArrayList<Items>) session.getAttribute("cartitems");
				 
				 if(list == null){
					 out.println("<h2>You havn't logged in!<br><a href=\"/project/LogIn.html\">Login Page</a></h2><br>");	
                  }
				   else{
					   list.add(new Items(id, n,  d, p));
					   out.println("<h3><br>The following item is added in cart: "+id+":"+n+" "+d+" "+p+"<br></h3>");
				   }
				 session.setAttribute("cartitems", list);
				 out.println("<h2><a href=\"http://localhost:8080/project/Home\" style=\"padding:10px;\">back</a>");
				 out.println("<a href=\"http://localhost:8080/project/ViewCart\" style=\"padding:10px;\">View Cart</a></h2></body></html>");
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