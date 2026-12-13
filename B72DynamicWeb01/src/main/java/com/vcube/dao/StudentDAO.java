package com.vcube.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vcube.model.LoginModel;
import com.vcube.model.StudentModel;
import com.vcube.utility.DbConnection;

public class StudentDAO implements StudentDAOInterface {

	//StudentModel sm=new StudentModel();
	boolean status=false;
	Connection con=null;
	DbConnection d=new DbConnection();
	
	@Override
	public boolean insertStudentInfo(StudentModel sm) {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch723","root","root");
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?,?)");
			ps.setString(1,sm.getUsername());
			ps.setString(2, sm.getFirstname());
			ps.setString(3, sm.getLastname());
			ps.setString(4, sm.getPassword());
			
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				status=true;
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public boolean loginStudent(LoginModel lm) {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch723","root","root");
			PreparedStatement ps=con.prepareStatement("select username,password from student where username=? and password=?");
			ps.setString(1,lm.getUsername());
			ps.setString(2, lm.getPassword());
			ResultSet rs=ps.executeQuery();
			int count=0;
			
			while(rs.next())
			{		
				count++;
				//status=true;
			}
			if(count>0)
			{
				status=true;
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return status;
		//return false;
	}
	
	//ALL Students info
	public List<StudentModel> getAllStudents(){
		 
		List<StudentModel> l=new ArrayList<>();
		
		try {
			con= d.getConnection();
			PreparedStatement ps= con.prepareStatement("Select * from student" );
			ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				StudentModel sm=new StudentModel();	
				
				sm.setUsername(rs.getString(1));
				sm.setFirstname(rs.getString(2));
				sm.setLastname(rs.getString(3));
				sm.setPassword(rs.getString(4));
				
				l.add(sm);
				
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return l;
	}

	//get student details
	public StudentModel getStudentByUsername(String username) {

	    StudentModel sm = null;

	    try {
	        Connection con = d.getConnection();

	        String sql = "SELECT * FROM student WHERE username=?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            sm = new StudentModel();

	            sm.setUsername(rs.getString(1));
	            sm.setFirstname(rs.getString(2));
	            sm.setLastname(rs.getString(3));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return sm;
	}

	//Delete
	public boolean deleteStudentByUsername(String username)
	{
		
		try {
			
			con= d.getConnection();
			
			PreparedStatement ps= con.prepareStatement("delete from student where username=?" );
			ps.setString(1,username);		
			int rows=ps.executeUpdate();
			
			if(rows>0)
			{
				status=true;
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return status;
	}

	public boolean updateStudentByUsername(StudentModel sm)
	{
		
		try {
			
			con= d.getConnection();
			//StudentModel sm=new StudentModel(); 
			
			PreparedStatement ps= con.prepareStatement("update student set firstname=? , lastname=? where username=?" );
			ps.setString(1, sm.getFirstname());
			ps.setString(2, sm.getLastname());		
			ps.setString(3,sm.getUsername());	
			
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				System.out.println("Updated succ from dao");
				status=true;
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return status;
	}
}
