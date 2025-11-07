package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dto.ResponseStatusDTO;
import com.entity.Department;

@Repository
public class DepartmentDAO {

	@Autowired
	private SessionFactory sessionFactory;

	private Session session() {
		return sessionFactory.getCurrentSession();
	}

	public ResponseStatusDTO saveDepartment(Department dept) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			sessionFactory.getCurrentSession().save(dept);
			response.setResponseStatus("SUCCESS");
			response.setMessage("Department created successfully");
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error while saving department: " + e.getMessage());
		}
		return response;
	}

	public ResponseStatusDTO updateDepartment(Department dept) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			sessionFactory.getCurrentSession().update(dept);
			response.setResponseStatus("SUCCESS");
			response.setMessage("Department updated successfully");
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error while updating department: " + e.getMessage());
		}
		return response;
	}

	public List<Department> getDepartment(Long deptId) {
		try {
			String hql = "FROM Department WHERE (:id IS NULL OR deptId = :id)";
			Query<Department> query = sessionFactory.getCurrentSession().createQuery(hql, Department.class);
			query.setParameter("id", deptId);
			return query.list();
		} catch (Exception e) {
			return new ArrayList<>();
		}
	}

	public ResponseStatusDTO removeDepartment(Long deptId) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		Department dept = session().get(Department.class, deptId);
		if (dept != null) {
			session().delete(dept);

			response.setResponseStatus("SUCCESS");
			response.setMessage("Department deleted successfully");
		} else {
			response.setResponseStatus("FAILED");
			response.setMessage("Department not found");
		}
		return response;
	}
}
