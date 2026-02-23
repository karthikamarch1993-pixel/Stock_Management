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


@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		String productname=request.getParameter("productname");
		double price=Double.parseDouble(request.getParameter("price"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		try {
			response.setContentType("text/html");
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthika","root","root");
			Statement stmt=con.createStatement();
			int val=stmt.executeUpdate("insert into product(ProductName,Price,Quantity)values('"+productname+"','"+price+"','"+quantity+"')");
			if(val==1)
			{
				out.println("Row inserted successfully..........");
				out.println("<a href='Admin.html'>Back To Admin</a>");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
