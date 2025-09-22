package com.servletprogram;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class requestdisptacherprogram
 */
@WebServlet("/program")
public class requestdisptacherprogram extends HttpServlet {
		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// read the form data
		String username = request.getParameter("user");
		String password = request.getParameter("pass");
		//set the attribute in the form of key value pair
		request.setAttribute("user",username);
		request.setAttribute("pass", password);
		//forward the request to the servlet 
		RequestDispatcher rd = request.getRequestDispatcher("forwardpgm");
		rd.forward(request, response);
		
		
		
	}

	

}
