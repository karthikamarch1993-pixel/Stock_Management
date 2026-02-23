package weblayer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
throws ServletException, IOException {

response.setContentType("text/html");
PrintWriter out = response.getWriter();

HttpSession session = request.getSession(false);

if (session == null) {
out.println("<h2>No Session Found</h2>");
return;
}

Map<Integer, Integer> cart =
  (Map<Integer, Integer>) session.getAttribute("cart");

String[] selectedProducts = request.getParameterValues("buyPid");

if (selectedProducts == null) {
out.println("<h2>No Products Selected</h2>");
return;
}

out.println("<html><head><title>Order Bill</title>");
out.println("<style>");
out.println("body{font-family:Arial;background:#f1f3f6;padding:20px;}");
out.println(".bill{background:white;width:70%;margin:auto;padding:20px;border-radius:10px;box-shadow:0 4px 12px rgba(0,0,0,0.1);}");
out.println("h2{text-align:center;color:#2874f0;}");
out.println("table{width:100%;border-collapse:collapse;margin-top:20px;}");
out.println("th,td{padding:10px;border-bottom:1px solid #ddd;text-align:center;}");
out.println("th{background:#2874f0;color:white;}");
out.println(".total{font-size:20px;font-weight:bold;text-align:right;margin-top:20px;}");
out.println(".success{color:green;font-size:18px;text-align:center;margin-top:20px;}");
out.println("</style>");
out.println("</head><body>");

out.println("<div class='bill'>");
out.println("<h2>🧾 Order Invoice</h2>");
out.println("<table>");
out.println("<tr><th>Name</th><th>Price</th><th>Qty</th><th>Total</th></tr>");

double grandTotal = 0;

try {
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection(
      "jdbc:mysql://localhost:3306/karthika",
      "root", "root");

for (String pidStr : selectedProducts) {

  int pid = Integer.parseInt(pidStr);
  int qty = cart.get(pid);

  Statement stmt = con.createStatement();
  ResultSet rs = stmt.executeQuery(
          "select * from product where id=" + pid);

  if (rs.next()) {

      String name = rs.getString("ProductName");
      double price = rs.getDouble("Price");
      double total = price * qty;

      grandTotal += total;

      out.println("<tr>");
      out.println("<td>" + name + "</td>");
      out.println("<td>₹ " + price + "</td>");
      out.println("<td>" + qty + "</td>");
      out.println("<td>₹ " + total + "</td>");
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
out.println("<div class='total'>Grand Total: ₹ " + grandTotal + "</div>");
out.println("<div class='success'>✅ Order Placed Successfully!</div>");
out.println("<br><div style='text-align:center;'><a href='userServlet'>Continue Shopping</a></div>");
out.println("</div>");
out.println("</body></html>");

// Clear cart after order
session.removeAttribute("cart");
}
}