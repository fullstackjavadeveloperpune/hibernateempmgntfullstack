package com.fullstack.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.fullstack.entity.Employee;

public class EmployeeDaoImpl implements IEmployeeDao {

	private SessionFactory factory = new Configuration().configure().buildSessionFactory();

	@Override
	public void signUp(Employee employee) {
		// TODO Auto-generated method stub

		Session session = factory.openSession();

		Transaction transaction = session.beginTransaction();

		session.save(employee);

		transaction.commit();

	}

	@Override
	public boolean signIn(String empEmailId, String empPassword) {
		// TODO Auto-generated method stub

		boolean flag = false;

		for (Employee employee : findAll()) {
			if (employee.getEmpEmailId().equals(empEmailId) && employee.getEmpPassword().equals(empPassword)) {
				flag = true;
				break;
			}
		}
		return flag;
	}

	@Override
	public List<Employee> findAll() {
		// TODO Auto-generated method stub

		Session session = factory.openSession();

		return session.createQuery("from Employee").list();
	}

}
