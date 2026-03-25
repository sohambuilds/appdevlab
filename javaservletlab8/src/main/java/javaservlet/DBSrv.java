package javaservlet;
import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;
import java.sql.*;

public class DBSrv extends HttpServlet {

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
"SELECT name, job, sal FROM employee WHERE empno=?"
);

System.out.println("Database Connected Successfully");

}
catch(Exception e){
e.printStackTrace();
}

}
public void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

res.setContentType("text/html");
PrintWriter pw = res.getWriter();


try{

int no = Integer.parseInt(req.getParameter("eno"));

ps.setInt(1,no);

ResultSet rs = ps.executeQuery();

if(rs.next()){

pw.println("<table border='1' bgcolor='pink' align='center'>");
pw.println("<tr><th>Name</th><th>Job</th><th>Salary</th></tr>");
pw.println("<tr>");
pw.println("<td>"+rs.getString(1)+"</td>");
pw.println("<td>"+rs.getString(2)+"</td>");
pw.println("<td>"+rs.getDouble(3)+"</td>");
pw.println("</tr>");
pw.println("</table>");

}
else{
pw.println("Employee not found");
}

rs.close();

}
catch(Exception e){
pw.println(e);
}

}

public void destroy(){

try{

if(ps!=null)
ps.close();

if(con!=null)
con.close();

}
catch(Exception e){
e.printStackTrace();
}

}

}