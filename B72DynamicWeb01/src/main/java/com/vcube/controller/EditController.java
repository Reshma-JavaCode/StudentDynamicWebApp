package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.dao.StudentDAO;
import com.vcube.model.StudentModel;


@WebServlet("/EditController")
public class EditController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String username= request.getParameter("username");
		
		//StudentModel sm=new StudentModel();
		StudentDAO sd=new StudentDAO();
		
		StudentModel sm=sd.getStudentByUsername(username);
		
		request.setAttribute("student", sm);
		
		RequestDispatcher rd=request.getRequestDispatcher("edit.jsp");
		rd.forward(request, response);
			
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String username=request.getParameter("username");
		String firstname=request.getParameter("firstname");
		String lastname=request.getParameter("lastname");
		//String password=request.getParameter("password");
		
		System.out.println(username+" "+firstname+" "+lastname);
		
		
		StudentModel sm=new StudentModel();
		sm.setUsername(username);
		sm.setFirstname(firstname);
		sm.setLastname(lastname);
		
		StudentDAO sd=new StudentDAO();
		boolean status=sd.updateStudentByUsername(sm);
		
		if(status)
		{
			System.out.println("Updated on browser from update controller");
			RequestDispatcher rd=request.getRequestDispatcher("home.jsp");
			rd.forward(request, response);
		}
		}
		
}
