import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class Bill extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			
			PrintWriter  out = response.getWriter();
			
			HttpSession session = request.getSession(false);
			boolean check = false;
			if(session != null){
			
				 ArrayList<Items> list = (ArrayList<Items>) session.getAttribute("cartitems");
				 
				 if(list == null){
					out.println("list not inititated");	  

                 }
				 else if(list.size() == 0){
					session.setAttribute("checkBillStatus", check);
				 }
				 else{
					  int bill = 0;
					  for(int i = 0; i < list.size(); i++){
						  bill += Integer.parseInt(list.get(i).price);
						  check = true;
					  }
					  out.println("<br>Total bill: "+bill+" Rs<br>");
					  session.setAttribute("checkBillStatus", check);
					  session.setAttribute("bill", bill);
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