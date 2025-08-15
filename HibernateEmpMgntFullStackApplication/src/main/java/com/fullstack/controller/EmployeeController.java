package com.fullstack.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.fullstack.entity.Employee;
import com.fullstack.service.EmployeeServiceImpl;
import com.fullstack.service.IEmployeeService;

/**
 * Servlet implementation class EmployeeController
 */
@WebServlet("/EmployeeController")
public class EmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EmployeeController() {
		super();
		// TODO Auto-generated constructor stub
	}

	IEmployeeService employeeService = new EmployeeServiceImpl();

	String SIGNUP_PAGE = "/signup.jsp";
	String SIGN_PAGE = "/signin.jsp";
	String SHOWDATA_PAGE = "/show.jsp";

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());

		String redirect = "";

		String action = request.getParameter("action");

		String empName = request.getParameter("empName");

		if (action.equals("signup") && empName != null) {

			String empAddress = request.getParameter("empAddress");

			double empSalary = Double.valueOf(request.getParameter("empSalary"));

			long empContactNumber = Long.valueOf(request.getParameter("empContactNumber"));

			String empDepartment = "";

			String depts[] = request.getParameterValues("empDepartment");

			for (int i = 0; i < depts.length; i++) {
				empDepartment += depts[i] + " ";
			}

			String empGender = request.getParameter("empGender");

			Date empDOB = null;

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			try {
				empDOB = simpleDateFormat.parse(request.getParameter("empDOB"));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			String empEmailId = request.getParameter("empEmailId");

			String empPassword = request.getParameter("empPassword");

			Employee employee = new Employee(empName, empAddress, empSalary, empContactNumber, empDepartment, empGender,
					empDOB, empEmailId, empPassword);

			employeeService.signUp(employee);

			redirect = SIGN_PAGE;
		} else if (action.equals("signin")) {

			String empEmailId = request.getParameter("empEmailId");

			String empPassword = request.getParameter("empPassword");

			if (employeeService.signIn(empEmailId, empPassword)) {
				request.setAttribute("empList", employeeService.findAll());
				redirect = SHOWDATA_PAGE;
			} else {
				request.setAttribute("msg", "Invalid Credentials!!!!!!");
				redirect = SIGN_PAGE;
			}

		}

		RequestDispatcher dispatcher = request.getRequestDispatcher(redirect);

		dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
