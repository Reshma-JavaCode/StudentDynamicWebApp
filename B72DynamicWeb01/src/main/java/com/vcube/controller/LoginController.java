package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.vcube.dao.StudentDAO;
import com.vcube.model.LoginModel;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String username=request.getParameter("username");
		String password=request.getParameter("password");
		
		System.out.println(username);
		
		LoginModel lm=new LoginModel();
		lm.setUsername(username);
		lm.setPassword(password);
		
		StudentDAO sd=new StudentDAO();
		boolean status=sd.loginStudent(lm);
		
		if(status)
		{
			System.out.println("Login successfull");
			//request.setAttribute("username", username);
			
			HttpSession session= request.getSession();
			session.setAttribute("username", username);
			
			RequestDispatcher rd=request.getRequestDispatcher("home.jsp");
			rd.forward(request, response);
			
		}
		else
		{
			System.out.println("Login failed!!!");
			RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
	
		}
		
	}

}
