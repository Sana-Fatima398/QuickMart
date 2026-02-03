import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class AHome extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{	
			PrintWriter  out = response.getWriter();	
			HttpSession session = request.getSession(false);
			if(session == null){
				out.println("<html><body><h2>Log In to cotinue<br><a href=\"/project/LogIn.html\">Login</a></h2></body></html>");
			}
			else{
				out.println("<html><head><title>AHome</title><style>a{margin: 15px;}</style></head>");
				out.println("<body><header><h1>Shopping Website</h1></header>");
				out.println("<div><h1><a href=\"/project/AddItem.html\">Add</a>");
				out.println("<a href=\"/project/RemoveItem.html\">Remove</a><a href=\"/project/UpdateItem.html\">Update</a>");
				out.println("<a href=\"/project/ModifyOrder\">ModifyOrder</a><a href=\"/project/LogOut\">Logout</a></h1>");
				out.println("</div></body></html>");
			}
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}