package com.fullstack.dao;

import java.util.List;

import com.fullstack.entity.Employee;

public interface IEmployeeDao {

	void signUp(Employee employee);

	boolean signIn(String empEmailId, String empPassword);

	List<Employee> findAll();

}
