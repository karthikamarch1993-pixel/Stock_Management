package weblayer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;
@WebServlet("/ViewCartServlet")
public class ViewCartServlet extends HttpServlet{
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    HttpSession session = request.getSession(false);
    Map<Integer, Integer> cart =
            (Map<Integer, Integer>) session.getAttribute("cart");

    if (cart == null || cart.isEmpty()) {
        out.println("<h2>Your Cart is Empty</h2>");
        return;
    }
    out.println("<style>");
    out.println("body{font-family:Arial;background:#f1f3f6;}");
    out.println("table{width:80%;margin:auto;background:white;border-collapse:collapse;}");
    out.println("th,td{padding:12px;border-bottom:1px solid #ddd;text-align:center;}");
    out.println("th{background:#2874f0;color:white;}");
    out.println(".total{font-size:20px;font-weight:bold;text-align:center;margin:20px;}");
    out.println(".btn{background:#fb641b;color:white;padding:10px 15px;border:none;border-radius:4px;}");
    out.println("</style>");
    out.println("<h2>Your Cart</h2>");
    out.println("<form action='PlaceOrderServlet' method='post'>");
    out.println("<table border='1'>");
    out.println("<tr><th>Select</th><th>Name</th><th>Price</th><th>Qty</th></tr>");

    double total = 0;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/karthika",
                "root", "root");

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            int pid = entry.getKey();
            int qty = entry.getValue();

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "select * from product where id=" + pid);

            if (rs.next()) {
                double price = rs.getDouble("Price");
                total += price * qty;

                out.println("<tr>");
                out.println("<td><input type='checkbox' name='buyPid' value='" + pid + "' checked></td>");
                out.println("<td>" + rs.getString("ProductName") + "</td>");
                out.println("<td>" + price + "</td>");
                out.println("<td>" + qty + "</td>");
                out.println("</tr>");
            }

            rs.close();
            stmt.close();
        }

        con.close();

    } catch (Exception e) {
        out.println(e.getMessage());
    }

    out.println("</table>");
    out.println("<h3>Total: " + total + "</h3>");
    out.println("<input type='submit' value='Place Order'>");
    out.println("</form>");
}
}