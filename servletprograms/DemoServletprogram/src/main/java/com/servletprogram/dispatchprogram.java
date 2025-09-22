package com.servletprogram;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class dispatchprogram
 */
@WebServlet("/dispatchprogram")
public class dispatchprogram extends HttpServlet {
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("user");
		String password = request.getParameter("pass");
		request.setAttribute("user",username);
		request.setAttribute("pass", password);
		RequestDispatcher rd1 = request.getRequestDispatcher("includeprgm");
		rd1.include(request, response);
		
		
		
	}

}
