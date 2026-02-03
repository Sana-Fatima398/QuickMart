import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class AddItem extends HttpServlet{
	
	public void process(HttpServletRequest request, HttpServletResponse response){
		try{
				
			HttpSession session = request.getSession(false);
			
			PrintWriter  out = response.getWriter();
			if(session != null){
				
				String name = request.getParameter("name");
				String desc = request.getParameter("desc");
				String price = request.getParameter("price");
				String quantity = request.getParameter("quantity");
				
				ClassDAO itemDAO = new ClassDAO();
				
				int result = itemDAO.addItem(name, desc, price, quantity);
				
				if(result == 1){
					out.println("<html><head><title>Added</title></head><body><h1><a href=\"/project/AHome\">Home</a><br>Your item is added successfully</h1>");
				}
				else{
					out.println("<html><head><title>Adding Failed</title></head><body><h1><a href=\"/project/AHome\">Home</a><br>fail to add the item</h1></body></html>");
				}
			}
			else{
				 out.println("<html><head></head><body>LogIn to add item<br><a href=\"/project/LogIn.html\">Login Page</a></body></html>"); 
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