package javaservlet;
import javax.servlet.*;

import java.io.*;
import java.util.Calendar;

public class GreetingSrv extends GenericServlet {

    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException{

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);

        String greeting;
        String imageUrl;
        
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning!";
            imageUrl = "https://cdn-icons-png.flaticon.com/512/869/869869.png";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon!";
            imageUrl = "https://cdn-icons-png.flaticon.com/512/869/869869.png";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening!";
            imageUrl = "https://cdn-icons-png.flaticon.com/512/3246/3246873.png";
        } else {
            greeting = "Good Night!";
            imageUrl = "https://cdn-icons-png.flaticon.com/512/547/547433.png";
        }

        pw.println("<html><body style='text-align:center;'>");
        pw.println("<h1>" + greeting + "</h1>");
        pw.println("<img src='" + imageUrl + "' width='200' height='200'>");
        pw.println("<p>Current time: " + hour + ":00</p>");
        pw.println("</body></html>");
        System.out.println("GreetingSrv accessed at " + hour + ":00");

        pw.close();
    }
    
}
