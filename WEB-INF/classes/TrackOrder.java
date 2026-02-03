import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class TrackOrder extends HttpServlet{

	public void process(HttpServletRequest request, HttpServletResponse response){
	
		try{
			HttpSession session = request.getSession(false);
			
			if(session != null){
				String id = (String)session.getAttribute("userid");
				ClassDAO od = new ClassDAO();
				ArrayList<Orders> orders = od.trackOrder(id);
				
				PrintWriter  out = response.getWriter();
				if(orders.size() == 0){
					out.println("<html><body><h3>You havn't order anything!</h3><br><a href=\"http://localhost:8080/project/Home\">Back</a></body></html>");
				}
				else{
					out.println("<html><head><title>Track Order</title></head><body><h1>Track Order</h1><table style=\"margin:auto;\">");
					out.println("<tr style=\"padding: 10px;\"><th>OrderId</th><th>Description</th><th>Bill</th><th>Status</th></tr>");
					
					for(int i = 0; i < orders.size(); i++){
						out.println("<tr style=\"padding: 10px;\">");
						out.println("<td style=\"padding: 20px;\">"+orders.get(i).orderId+"</td>");
						out.println("<td style=\"padding: 20px;\">"+orders.get(i).orderDescription+"</td>");
						out.println("<td style=\"padding: 20px;\">"+orders.get(i).bill+"</td>");
						out.println("<td style=\"padding: 20px;\">"+orders.get(i).status+"</td>");
						out.println("</tr>");
					}
					out.println("</table><br><h3><a href=\"http://localhost:8080/project/Home\">Back</a></h3></body></html>");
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
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
		process(request, response);
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
		process(request, response);
	}
}