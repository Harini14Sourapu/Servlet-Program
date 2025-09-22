package com.servletpgm;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/process")
public class ProcessingFormData extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//how to read the form data
		String username=request.getParameter("user");
		String password=request.getParameter("pass");
		
		String[] subjects=request.getParameterValues("subject");
		
		//set the response type for form data
		response.setContentType("text/html");
		
		//response to the client
		PrintWriter out=response.getWriter();
		
		out.println("<h1> Welcome to, "+username+" </h1>");
		out.println("<h1> Welcome to, "+password+" </h1>");
		
		for(String string:subjects)
			out.println("<h1> The subject name is, "+string+"</h1>");
		
		if(username.equals("Harini") && password.equals("1234")) 
		{
		out.println("<h1> Valid Login </h1>");
		}
		else {
			out.println("<h1> Invalid Login </h1>");
		}
		
		
			

}
}
