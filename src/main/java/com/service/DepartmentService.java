package com.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.DepartmentDAO;
import com.dto.DepartmentDTO;
import com.dto.ResponseStatusDTO;
import com.entity.Department;

@Service
@Transactional
public class DepartmentService {

	@Autowired
	private DepartmentDAO departmentDAO;

	public ResponseStatusDTO saveDepartment(DepartmentDTO dto) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			Department dept = new Department();
			dept.setDeptName(dto.getDeptName());
			dept.setDeptLocation(dto.getDeptLocation());
			response = departmentDAO.saveDepartment(dept);
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error: " + e.getMessage());
		}
		return response;
	}

	public ResponseStatusDTO updateDepartment(DepartmentDTO dto) {
		ResponseStatusDTO response = new ResponseStatusDTO();
		try {
			Department dept = new Department();
			dept.setDeptId(dto.getDeptId());
			dept.setDeptName(dto.getDeptName());
			dept.setDeptLocation(dto.getDeptLocation());

			response = departmentDAO.updateDepartment(dept);
		} catch (Exception e) {
			response.setResponseStatus("FAILED");
			response.setErrorMessage("Error in service layer: " + e.getMessage());
		}
		return response;
	}

	public List<DepartmentDTO> getDepartment(Long deptId) {
		List<DepartmentDTO> result = new ArrayList<>();
		List<Department> deptList = departmentDAO.getDepartment(deptId);
		if (deptList != null) {
			for (Department d : deptList) {
				DepartmentDTO dto = new DepartmentDTO();
				dto.setDeptId(d.getDeptId());
				dto.setDeptName(d.getDeptName());
				dto.setDeptLocation(d.getDeptLocation());
				result.add(dto);
			}
		}
		return result;
	}

	public ResponseStatusDTO removeDepartment(Long deptId) {
		return departmentDAO.removeDepartment(deptId);
	}
}
