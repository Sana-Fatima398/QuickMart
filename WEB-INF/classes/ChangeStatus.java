import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;
import java.util.*;

public class ChangeStatus extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			
			HttpSession session = request.getSession(false);
			
			if(session != null){
				
				PrintWriter  out = response.getWriter();
				
				out.println("<html><head><title>Change Status</title></head><body>");
				out.println("<header></header><h3><a href=\"http://localhost:8080/project/AHome\">Back to home</a></h3>");
				
			
					String oid = request.getParameter("orderid");
					out.println("<form action=\"OrderStatus\" method=\"post\">");
					
					
					out.println("Enter the new status: ");
					out.println("<input type=\"text\" name=\"status\" required>");
				
					out.println("<input type=\"hidden\" name=\"orderid\" value=\""+oid+"\">");
					
					out.println("<input type=\"submit\" value=\"Change Status\">");
					
					out.println("</form></body></html>");
				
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
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		
		try{
		PrintWriter  out = response.getWriter();
		
		
		out.println("<html><body>Illegal access<br><a href=\"/project/LogIn.html\"></body></html>");
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
}