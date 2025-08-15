package com.fullstack.service;

import java.util.List;

import com.fullstack.dao.EmployeeDaoImpl;
import com.fullstack.dao.IEmployeeDao;
import com.fullstack.entity.Employee;

public class EmployeeServiceImpl implements IEmployeeService {

	IEmployeeDao employeeDao = new EmployeeDaoImpl();

	@Override
	public void signUp(Employee employee) {
		// TODO Auto-generated method stub
		employeeDao.signUp(employee);
	}

	@Override
	public boolean signIn(String empEmailId, String empPassword) {
		// TODO Auto-generated method stub
		return employeeDao.signIn(empEmailId, empPassword);
	}

	@Override
	public List<Employee> findAll() {
		// TODO Auto-generated method stub
		return employeeDao.findAll();
	}

}
