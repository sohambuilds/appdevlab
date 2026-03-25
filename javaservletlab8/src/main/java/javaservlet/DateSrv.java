package javaservlet;
import javax.servlet.*;

import java.io.*;

public class DateSrv extends GenericServlet {

    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException{

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        java.util.Date d1 = new java.util.Date();

        pw.println("Date and Time is: " + d1.toString());

        pw.close();

    }
    
}
