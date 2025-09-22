package com.servletprogram;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class includeprgm
 */
@WebServlet("/includeprgm")
public class includeprgm extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String a2 = (String) request.getAttribute("user");
		out.println("<h1> Welcome to username:"+a2+"</h1>");
		String a3 = (String) request.getAttribute("pass");
		out.println("<h1> password :"+a3+"</h1>");
		
	}

}
