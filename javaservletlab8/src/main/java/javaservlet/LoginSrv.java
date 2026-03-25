package javaservlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class LoginSrv extends HttpServlet {

    Connection con;
    PreparedStatement ps;

    public void init() {
        try {
            ServletContext ctx = getServletContext();

            String driver = ctx.getInitParameter("driver");
            String url = ctx.getInitParameter("url");
            String user = ctx.getInitParameter("user");
            String password = ctx.getInitParameter("password");

            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);

            ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );

            System.out.println("LoginSrv: Database Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pw.println("<h2 style='color:green; text-align:center;'>Login Successful!</h2>");
                pw.println("<p style='text-align:center;'>Welcome, " + rs.getString("username") + "!</p>");
            } else {
                pw.println("<h2 style='color:red; text-align:center;'>Login Failed!</h2>");
                pw.println("<p style='text-align:center;'>Invalid username or password.</p>");
                pw.println("<p style='text-align:center;'><a href='login.html'>Try Again</a></p>");
            }

            rs.close();
        } catch (Exception e) {
            pw.println(e);
        }
    }

    public void destroy() {
        try {
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
