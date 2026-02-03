import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class ModifyOrder extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter out = response.getWriter();
			 HttpSession session = request.getSession(false);
			 
			 if(session != null){
					out.println("<html><head><title>Order Status</title></head><h1>Change Order Status</h1><body>");
					
				
					out.println("<table style=\"border-spacing: 10px;border: 1.5px solid black;\"><tr style=\"padding: 10px;\">");
					out.println("<th>Order Id</th><th>Order Description</th><th>Bill</th><th>Address</th><th>Status</th><th>Customer Id</th></tr>");
					
					ClassDAO order = new ClassDAO();
				
					ArrayList<Orders> orders = order.getOrder();
					
					for(int i = 0; i < orders.size(); i++){	
						out.println("<tr>");
						out.println("<form action=\"ChangeStatus\" method=\"post\">");
						
							
							
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).orderId+"</td>");
						out.println("<input type=\"hidden\" name=\"orderid\" value=\""+orders.get(i).orderId+"\">");
							
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).orderDescription+"</td>");
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).bill+"</td>");
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).status+"</td>");
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).address+"</td>");
						out.println("<td style=\"padding: 10px;\">"+orders.get(i).customerId+"</td>");
						
							
						out.println("<td><input type=\"submit\" name=\"action\" value=\"Change Status\"></td>");
						
						out.println("</form></tr>");
						
				 }
				 out.println("</table>");
				 out.println("<br><a href=\"http://localhost:8080/project/AHome\">back</a></body></html>");
			 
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