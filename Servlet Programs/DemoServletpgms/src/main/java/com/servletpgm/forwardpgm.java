package com.servletpgm;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/forwardpgm")
public class forwardpgm extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//set the response type
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		//read the attribute name
		String a=(String)request.getAttribute("user");
		out.println("<h1> Welcome to Username:"+a+"</h1>");
		String b=(String)request.getAttribute("pass");
		out.println("<h1> Password:"+b+"</h1>");
		
		if(a.equals("Harini") && b.equals("1234")) 
		{
		out.println("<h1> Login successfull </h1>");
		}
		else {
			out.println("<h1> Not Valid </h1>");
		}
	
	}

}
