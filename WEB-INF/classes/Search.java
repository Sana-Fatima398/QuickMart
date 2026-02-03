import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.*;

public class Search extends HttpServlet{

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	
		try{
			PrintWriter  out = response.getWriter();
			String desc = request.getParameter("desc");
			
			ClassDAO search = new ClassDAO();
			ArrayList<Items> item = search.searchItem(desc);
			
			out.println("<html><head><title>Search</title><style>td{padding:20px;}</style></head><body><h1>Search</h1><h3><a href=\"/project/Home\">back</a></h3><table>");
			
			if(item.size() != 0){
				out.println("<tr><th>ItemId</th><th>Name</th><th>Description</th><th>Price</th></tr>");
				for(int i = 0; i < item.size(); i++){
					out.println("<tr><td>"+item.get(i).id+"</td>");
					out.println("<td>"+item.get(i).name+"</td>");
					out.println("<td>"+item.get(i).description+"</td>");
					out.println("<td>"+item.get(i).price+"</td></tr>");
				}
			}
			else{
				out.println("<h3>Item not found<br>");
			}
		
			out.println("</table></body></html>");
		}
		catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
	}
}