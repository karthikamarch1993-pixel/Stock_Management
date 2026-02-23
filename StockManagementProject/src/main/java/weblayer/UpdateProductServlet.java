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

@WebServlet("/UpdateProductServlet")
public class UpdateProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		int id=Integer.parseInt(request.getParameter("id"));
		String pname=request.getParameter("productname");
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		double price=Double.parseDouble(request.getParameter("price"));
		try {
			response.setContentType("text/html");
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthika","root","root");
			Statement stmt=con.createStatement();
			int val=stmt.executeUpdate("update product set ProductName='"+pname+"',Price='"+price+"',Quantity='"+quantity+"' where id='"+id+"'");
			if(val>0)
			{
				out.println("updated successfully");
				out.println("<a href='ViewProductServlet'>Back to View</a>");
			}
			else
			{
				out.println("updation Failed");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
