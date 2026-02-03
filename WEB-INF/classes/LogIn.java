import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class LogIn extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			PrintWriter  out = response.getWriter();
					
			String id = request.getParameter("id");
			String pd = request.getParameter("pd");
			
			ClassDAO obj = new ClassDAO();
			String result = obj.getLoginInfo(id, pd);
			
			if(result != null){
				
				HttpSession session = request.getSession(true);	
				session.setAttribute("userid", id);
						
				if(result.equals("user")){
					ArrayList<Items> list = new ArrayList<Items>();
					session.setAttribute("cartitems", list);
					response.sendRedirect("/project/Home");
				}
				else{
					response.sendRedirect("/project/AHome");
				}
		 
			}
			else{
				out.println("<html><body>User Not Found or Authentication Problem<br>");
				out.println("<a href=\"/project/LogIn.html\">Back to Login</a></body></html>");
			}
				
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
	
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		
			try{
			response.sendRedirect("/project/LogIn.html");
			
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
}