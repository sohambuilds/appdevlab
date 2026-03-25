package javaservlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class MaritalSrv extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        String address = req.getParameter("address");
        String maritalStatus = req.getParameter("maritalStatus");

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><body bgcolor='lavender'><center>");
        out.println("<h2>More Details</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Age: " + age + "</p>");
        out.println("<p>Address: " + address + "</p>");

        if ("married".equalsIgnoreCase(maritalStatus)) {
            out.println("<h3>Married - Enter Details</h3>");
            out.println("<form>");
            out.println("Spouse Name: <input type='text' name='spouseName' required><br><br>");
            out.println("Date of Marriage: <input type='date' name='marriageDate' required><br><br>");
            out.println("<input type='submit' value='Submit'>");
            out.println("</form>");
        } else {
            out.println("<h3>Unmarried - Enter Details</h3>");
            out.println("<form>");
            out.println("When will you get married: <input type='date' name='plannedMarriageDate' required><br><br>");
            out.println("Why do you want to get married: <input type='text' name='marriageReason' required><br><br>");
            out.println("<input type='submit' value='Submit'>");
            out.println("</form>");
        }

        out.println("</center></body></html>");
    }
}
