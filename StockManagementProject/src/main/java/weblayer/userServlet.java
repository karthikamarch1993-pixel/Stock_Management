package weblayer;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/userServlet")
public class userServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Products</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;margin:0}");
        out.println(".header{background:#ff3f6c;color:white;padding:15px;text-align:center;font-size:22px}");
        out.println(".container{display:flex;flex-wrap:wrap;justify-content:center;padding:20px}");
        out.println(".card{background:white;width:220px;margin:15px;padding:15px;border-radius:10px;box-shadow:0 4px 8px rgba(0,0,0,0.1);text-align:center}");
        out.println(".price{color:green;font-weight:bold;margin:5px}");
        out.println(".btn{background:#ff3f6c;color:white;border:none;padding:8px 15px;border-radius:5px;cursor:pointer}");
        out.println(".btn:hover{background:#e6335f}");
        out.println("</style></head><body>");

        out.println("<div class='header'>Product List</div>");
        out.println("<div class='container'>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/karthika",
                    "root", "root");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from product");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("ProductName");
                double price = rs.getDouble("Price");

                out.println("<div class='card'>");
                out.println("<h3>" + name + "</h3>");
                out.println("<div class='price'>₹ " + price + "</div>");
                out.println("<form action='AddToCartServlet' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("Qty: <input type='number' name='qty_" + id + "' value='1' min='1'><br><br>");
                out.println("<input type='submit' value='Add To Cart' class='btn'>");
                out.println("</form>");
                out.println("</div>");
            }

            con.close();

        } catch (Exception e) {
            out.println(e.getMessage());
        }

        out.println("</div>");
        out.println("<div style='text-align:center'><a href='ViewCartServlet'>🛒 View Cart</a></div>");
        out.println("</body></html>");
    }
}