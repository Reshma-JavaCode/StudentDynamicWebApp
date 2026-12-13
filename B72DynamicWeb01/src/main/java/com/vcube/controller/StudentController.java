package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.dao.StudentDAO;
import com.vcube.model.StudentModel;

 @WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
   
     // Default constructor.      
    public StudentController() {
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		//ServletConfig: One for each servlet/jsp
		ServletConfig config= getServletConfig();
		String courseName=config.getInitParameter("Coursename");
		System.out.println(courseName);
		
		System.out.println("Servlet is working");
		
		String username=request.getParameter("username");
		String firstname=request.getParameter("firstname");
		String lastname=request.getParameter("lastname");
		String password=request.getParameter("password");
		String confirmPassword = request.getParameter("confirmPassword");

		
		System.out.println(username+" : "+firstname+" : "+lastname);
		
		
		StudentModel sm=new StudentModel();
		sm.setUsername(username);
		sm.setFirstname(firstname);
		sm.setLastname(lastname);
		sm.setPassword(password);
		
		StudentDAO sd=new StudentDAO();
		Boolean status=sd.insertStudentInfo(sm);
		
		if(status)
		{
		RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
		rd.forward(request, response);
		}
		
		else
		{
			RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
		}
		
	
	}

}
