import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class SignUp extends HttpServlet{

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			PrintWriter  out = response.getWriter();
			
			String name = request.getParameter("name");
			String email = request.getParameter("email");
			String phone= request.getParameter("phone");
			String type= request.getParameter("utype");
			String password = request.getParameter("password");
		
			Random num = new Random();
			int number = num.nextInt(10000);
			
			ClassDAO obj = new ClassDAO();
			int result = obj.signup(name, number, email, phone, password, type);
			
			if(result == 1){
				out.println("<html><head></head><body><h2>Your account is created<br>");
				out.println("your login id is:"+name+number+"<br></h2>Remember it<br><a href=\"/project/LogIn.html\">To Login Page</a>");
			}
			else{
				out.println("<html><head></head><body>Failed  to create account<br><a href=\"/project/LogIn.html\">To Login Page</a></body><html>");
			}
				
			
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
	
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		
		try{
		response.sendRedirect("/project/SignUp.html");
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
}