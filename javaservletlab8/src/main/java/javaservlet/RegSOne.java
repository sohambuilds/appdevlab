package javaservlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class RegSOne extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		String profession = req.getParameter("profession");

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		out.println("<html><body bgcolor='cyan'><center>");
		out.println("<h2>Registration - Step 2</h2>");
		out.println("<form action='registertwo' method='post'>");

		out.println("<input type='hidden' name='name' value='" + name + "'>");
		out.println("<input type='hidden' name='password' value='" + password + "'>");
		out.println("<input type='hidden' name='profession' value='" + profession + "'>");

		out.println("Email ID: <input type='email' name='email' required><br><br>");
		out.println("Phone Number: <input type='text' name='cell' required><br><br>");
		out.println("<input type='submit' value='Register Now'>");

		out.println("</form>");
		out.println("</center></body></html>");
	}
}
