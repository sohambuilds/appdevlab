package javaservlet;
import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

public class VoterSrv extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("name");
        String ageParam = req.getParameter("age");

        pw.println("<html><body>");

        
        if (name == null || name.trim().isEmpty()) {
            pw.println("<h2 style='color:red;'>Error: Name cannot be empty.</h2>");
            pw.println("<a href='http://localhost:9091/javaservletlab8/voter.html'>Back</a>");
            pw.println("</body></html>");
            pw.close();
            return;
        }

        // Validate age is a number
        int age;
        try {
            age = Integer.parseInt(ageParam);
        } catch (NumberFormatException e) {
            pw.println("<h2 style='color:red;'>Error: Age must be a valid number.</h2>");
            pw.println("<a href='http://localhost:9091/javaservletlab8/voter.html'>Back</a>");
            pw.println("</body></html>");
            pw.close();
            return;
        }

        // Validate age range
        if (age < 0 || age > 120) {
            pw.println("<h2 style='color:red;'>Error: Age must be between 0 and 120.</h2>");
            pw.println("<a href='http://localhost:9091/javaservletlab8/voter.html'>Back</a>");
            pw.println("</body></html>");
            pw.close();
            return;
        }

        pw.println("<h2>Eligibility Result</h2>");
        pw.println("<p><strong>Name:</strong> " + name.trim() + "</p>");
        pw.println("<p><strong>Age:</strong> " + age + "</p>");

        if (age >= 18) {
            pw.println("<p style='color:green; font-size:1.2em;'>" + name.trim() + " is <strong>eligible</strong> to vote.</p>");
        } else {
            int yearsLeft = 18 - age;
            pw.println("<p style='color:red; font-size:1.2em;'>" + name.trim() + " is <strong>not eligible</strong> to vote.</p>");
            pw.println("<p>" + yearsLeft + " more year(s) required.</p>");
        }

        pw.println("<a href='http://localhost:9091/javaservletlab8/voter.html'>Back</a>");
        pw.println("</body></html>");
        pw.close();
    }
}
