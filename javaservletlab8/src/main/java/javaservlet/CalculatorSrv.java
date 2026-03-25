package javaservlet;
import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

public class CalculatorSrv extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        pw.println("<h2>Calculator</h2>");
        pw.println("<form method='post'>");
        pw.println("Number 1: <input type='text' name='num1'><br><br>");
        pw.println("Number 2: <input type='text' name='num2'><br><br>");
        pw.println("<button name='op' value='sum'>Get Sum</button> ");
        pw.println("<button name='op' value='product'>Get Product</button>");
        pw.println("</form>");
        pw.close();
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        double num1 = Double.parseDouble(req.getParameter("num1"));
        double num2 = Double.parseDouble(req.getParameter("num2"));
        String op = req.getParameter("op");

        double result = op.equals("sum") ? num1 + num2 : num1 * num2;

        pw.println("<h2>Result: " + result + "</h2>");
        pw.println("<a href='calculator'>Back</a>");
        pw.close();

        pw.println("<h2>Result:" + result + "</h2>");
    }
    
}
