package com.servletprogram;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class processingformdata
 */
@WebServlet("/process")
public class processingformdata extends HttpServlet {
	
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//how to read the data
		String username = request.getParameter("user");
		String password = request.getParameter("pass");
		String[] sub = request.getParameterValues("fruits");
		//set the response type for form data
		response.setContentType("text/html");
		//response to the client
		PrintWriter out = response.getWriter();
		out.println("<h1> welcome to,"+username+"<h1>");
		out.println("<h1> welcome to,"+password+"<h1>");
		for(String string :sub) {
			out.println("<h1> the fruit name is,"+string+"</h1>");
		}
		if(username.equals("sowji") && password.equals("1234"))
		{
			out.println("<h1> valid </h1>");
		}
		else {
			out.println("<h1> Not valid </h1>");
		}
		
		
		
		

	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response); 
	}

}
