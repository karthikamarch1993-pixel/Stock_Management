package weblayer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/ViewProductServlet")
public class ViewProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Products</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;padding:40px;}");
        out.println("table{width:80%;margin:auto;border-collapse:collapse;background:white;}");
        out.println("th,td{padding:10px;border:1px solid #ccc;text-align:center;}");
        out.println("th{background:#4e73df;color:white;}");
        out.println("h1{text-align:center;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Product List</h1>");
        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Product Name</th>");
        out.println("<th>Price</th>");
        out.println("<th>Quantity</th>");
        out.println("</tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/karthika",
                    "root",
                    "root");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from product");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("ProductName") + "</td>");
                out.println("<td>" + rs.getDouble("Price") + "</td>");
                out.println("<td>" + rs.getInt("Quantity") + "</td>");
                out.println("</tr>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
}