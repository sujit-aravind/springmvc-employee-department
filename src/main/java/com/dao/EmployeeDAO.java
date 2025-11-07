package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dto.ResponseStatusDTO;
import com.entity.Employee;

@Repository
public class EmployeeDAO {

	@Autowired
	private SessionFactory sessionFactory;

	public ResponseStatusDTO saveEmployee(Employee emp) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			sessionFactory.getCurrentSession().save(emp);
			response.setResponseStatus("SUCCESS");
			response.setMessage("Employee created successfully");
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error while saving employee: " + e.getMessage());
		}
		return response;
	}

	public ResponseStatusDTO updateEmployee(Employee emp) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			sessionFactory.getCurrentSession().update(emp);
			response.setResponseStatus("SUCCESS");
			response.setMessage("Employee updated successfully");
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error while updating employee: " + e.getMessage());
		}
		return response;
	}

	@SuppressWarnings("unchecked")
	public List<Employee> getEmployee(Long empId) {
		try {
			String hql = "FROM Employee e LEFT JOIN FETCH e.department WHERE (:id IS NULL OR e.empId = :id)";
			Query<Employee> query = sessionFactory.getCurrentSession().createQuery(hql, Employee.class);
			query.setParameter("id", empId);
			return query.list();
		} catch (Exception e) {
			return new ArrayList<>();
		}
	}

	public ResponseStatusDTO removeEmployee(Long empId) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			Employee emp = sessionFactory.getCurrentSession().get(Employee.class, empId);

			if (emp != null) {
				sessionFactory.getCurrentSession().delete(emp);
				response.setResponseStatus("SUCCESS");
				response.setMessage("Employee deleted successfully");
			} else {
				response.setResponseStatus("FAILED");
				response.setErrorMessage("Employee not found with ID: " + empId);
			}
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error while deleting employee: " + e.getMessage());
		}

		return response;
	}

}