package com.vcube.dao;

import java.util.List;

import com.vcube.model.LoginModel;
import com.vcube.model.StudentModel;

public interface StudentDAOInterface {

	public boolean insertStudentInfo(StudentModel sm);
	public boolean loginStudent(LoginModel lm);
	public List<StudentModel> getAllStudents();
	public StudentModel getStudentByUsername(String username);
	public boolean deleteStudentByUsername(String username);
}
