package com.servletprogram;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class demoprogram
 */
@WebServlet("/demoprogram")
public class demoprogram extends HttpServlet {
	
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// set the response type
		response.setContentType("text/html");
		//give the response the client
		PrintWriter out = response.getWriter();
		out.println("<h1> Welcome to first servlet program </h1>");
		
		
		
		
	}

	

}
