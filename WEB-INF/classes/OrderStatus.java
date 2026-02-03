import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class OrderStatus extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			String oid = request.getParameter("orderid");
			String status = request.getParameter("status");
			
			ClassDAO x = new ClassDAO();
				
			int result = x.changeOrderStatus(oid, status);
			PrintWriter  out = response.getWriter();
			
			if(result == 1){
				out.println("<html><head></head><body>Successfully Changed Status<br><a href=\"/project/ModifyOrder\">back</a></body></html>");
			}
			else{
				out.println("<html><head></head><body>Failed to changed status<br><a href=\"/project/ModifyOrder\">back</a></body></html>");
			}
				
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}