package com.fullstack.service;

import java.util.List;

import com.fullstack.entity.Employee;

public interface IEmployeeService {

	void signUp(Employee employee);

	boolean signIn(String empEmailId, String empPassword);

	List<Employee> findAll();

}
