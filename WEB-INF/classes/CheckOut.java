import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class CheckOut extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();
			
			 HttpSession session = request.getSession(false);
			 
			 if(session != null){
				String id = (String)session.getAttribute("userid");
				ClassDAO checkout = new ClassDAO();
				Users user = checkout.getCheckoutData(id);
					
				if(user == null){
					out.println("User not registered");
				}
				else{
					out.println("<html><head><title>CheckOut</title></head><body><h1>Checkout</h1>");
					out.println("<h3><a href=\"/project/ViewCart\">Back</a></h3>");
					out.println("<br><form action=\"CreateOrder\" method=\"post\">");
								
					out.println("Name: "+user.name);			
					out.println("<br>Email: "+user.email);
					out.println("<br>Phone No: "+user.phone);
					out.println("<br>Shipping Addresss: ");
					out.println("<input type=\"text\" name=\"address\" required>");
						
					RequestDispatcher rd = request.getRequestDispatcher("/Bill");	
					rd.include(request, response);
				
					boolean value = (boolean) session.getAttribute("checkBillStatus");
					if(value == true){
						out.println("<input type=\"submit\"  value=\"Order it\"></form></body></html>");
					}
					else{
					out.println("<h3>You cant order if you dont have anything in cart</h3></form></body></html>");
					}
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
}