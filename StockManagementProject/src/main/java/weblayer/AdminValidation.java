package weblayer;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/AdminValidation")
public class AdminValidation extends HttpServlet {
	private static final long serialVersionUID = 1L;
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String user=request.getParameter("uname");
	String pwd=request.getParameter("pwd");
	if(user.equalsIgnoreCase("admin@gmail.com")&&pwd.equalsIgnoreCase("admin123"))
	{
		/*RequestDispatcher rd=request.getRequestDispatcher("Admin.html");
		rd.forward(request, response);*/
		response.sendRedirect("Admin.html");
	}
	else
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthika","root","root");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select * from userDetails where UserName='"+user+"'and Password='"+pwd+"'");
			while(rs.next())
			{
				HttpSession session=request.getSession(true);
				session.setAttribute("Username",user);
				response.sendRedirect("userServlet");
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
			}

}
