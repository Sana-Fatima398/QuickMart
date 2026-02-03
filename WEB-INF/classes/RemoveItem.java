import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class RemoveItem extends HttpServlet{

	public void process(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			HttpSession session = request.getSession(false);
			
			PrintWriter  out = response.getWriter();
			if(session != null){
		
				String id = request.getParameter("id");
				ClassDAO itemDAO = new ClassDAO();
				
				int result = itemDAO.deleteItem(id);
				
				if(result == 1){
						out.println("<html><head><title>Deleted</title></head><body><h1><a href=\"/project/AHome\">Home</a><br>Your item is deleted successfully</h1>");
				}
				else{
					out.println("<html><head><title>Delete Failed</title></head><body><h1><a href=\"/project/AHome\">Home</a><br>fail to delete the item</h1></body></html>");
				}
			}
			else{
				 out.println("<html><head></head><body>Wanted to remove items? Login into your account to do it<br><a href=\"/project/LogIn.html\">Login Page</a></body></html>");
			}
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
		process(request, response);
		
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
		process(request, response);
	}
}