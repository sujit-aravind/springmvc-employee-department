package com.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.EmployeeDAO;
import com.dto.EmployeeDTO;
import com.dto.ResponseStatusDTO;
import com.entity.Department;
import com.entity.Employee;

@Service
@Transactional
public class EmployeeService {

	@Autowired
	private EmployeeDAO employeeDAO;

	public ResponseStatusDTO saveEmployee(EmployeeDTO employeeDTO) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			Employee emp = new Employee();
			emp.setEmpName(employeeDTO.getEmpName());
			emp.setEmpSalary(employeeDTO.getEmpSalary());

			if (employeeDTO.getDeptId() != null) {
				Department dept = new Department();
				dept.setDeptId(employeeDTO.getDeptId());
				emp.setDepartment(dept);
			}

			response = employeeDAO.saveEmployee(emp);
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error: " + e.getMessage());
		}
		return response;
	}

	public ResponseStatusDTO updateEmployee(EmployeeDTO dto) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			Employee emp = new Employee();
			emp.setEmpId(dto.getEmpId());
			emp.setEmpName(dto.getEmpName());
			emp.setEmpSalary(dto.getEmpSalary());
			if (dto.getDeptId() != null) {
				Department dept = new Department();
				dept.setDeptId(dto.getDeptId());
				emp.setDepartment(dept);
			}
			response = employeeDAO.updateEmployee(emp);
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error: " + e.getMessage());
		}
		return response;
	}

	public List<EmployeeDTO> getEmployee(Long empId) {
		List<EmployeeDTO> dtoList = new ArrayList<>();
		List<Employee> empList = employeeDAO.getEmployee(empId);

		if (empList != null && !empList.isEmpty()) {
			for (Employee emp : empList) {
				EmployeeDTO dto = new EmployeeDTO();
				dto.setEmpId(emp.getEmpId());
				dto.setEmpName(emp.getEmpName());
				dto.setEmpSalary(emp.getEmpSalary());

				if (emp.getDepartment() != null) {
					dto.setDeptId(emp.getDepartment().getDeptId());
					dto.setDeptName(emp.getDepartment().getDeptName());
					dto.setDeptLocation(emp.getDepartment().getDeptLocation());
				}
				dtoList.add(dto);
			}
		}
		return dtoList;
	}

	public ResponseStatusDTO removeEmployee(Long empId) {
		return employeeDAO.removeEmployee(empId);
	}

}