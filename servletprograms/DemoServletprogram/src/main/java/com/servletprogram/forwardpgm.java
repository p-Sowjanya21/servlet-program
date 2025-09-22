package com.servletprogram;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class forwardpgm
 */
@WebServlet("/forwardpgm")
public class forwardpgm extends HttpServlet {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//set the response type
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		//read the attribute name
		String a = (String) request.getAttribute("user");
		out.println("<h1> Welcome to username:"+a+"</h1>");
		String a1 = (String) request.getAttribute("pass");
		out.println("<h1> password"+a1+"</h1>");
		
		if(a.equals("sowji") && a1.equals("1234"))
		{
			out.println("<h1> valid </h1>");
		}
		else {
			out.println("<h1> Not valid </h1>");
		}
		
		
		
	}

	
	

}
