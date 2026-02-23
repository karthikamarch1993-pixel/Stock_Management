package weblayer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		PrintWriter out=response.getWriter();
		try {
			response.setContentType("text/html");
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthika","root","root");
			Statement stmt=con.createStatement();
			int val=stmt.executeUpdate("delete from product where id='"+id+"'");
			if(val==1)
			{
				out.println("Deleted successfully...");
				out.println("<a href='ViewProductServlet'>Back To View</a>");
			}
			else
			{
				out.println("Invalid item id! ");
				out.println("<a href='Admin.html'>Back To Admin</a>");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
}
