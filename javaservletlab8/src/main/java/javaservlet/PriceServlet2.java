package javaservlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class PriceServlet2 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        double amt = Double.parseDouble(req.getParameter("amt"));
        int discount;

        if (amt >= 5000) {
            discount = 30;
        } else if (amt >= 2000) {
            discount = 20;
        } else {
            discount = 10;
        }

        double discountAmount = (amt * discount) / 100.0;
        double finalAmount = amt - discountAmount;

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Total Amount: " + amt + "</h2>");
        out.println("<h2>Discount: " + discount + "%</h2>");
        out.println("<h2>Final Amount: " + finalAmount + "</h2>");
        out.println("</body></html>");
    }
}
