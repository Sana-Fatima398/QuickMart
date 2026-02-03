import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class LogOut extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			HttpSession session = request.getSession(false);
			PrintWriter out = response.getWriter();
			if(session != null){
				session.invalidate();
				response.sendRedirect("/project/LogIn.html");
			}
			else{
				out.println("<html><body><h1>You havnt logged in.</h1><a href=\"/project/LogIn.html\">LogIn Page</a></body></html>");
			}
			
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}