package com.controller;

import java.util.ArrayList;
import java.util.List;

import com.dto.DepartmentDTO;
import com.dto.ResponseStatusDTO;
import com.service.DepartmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rest/department")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(value = "/saveDepartment", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<?> saveDepartment(@RequestBody DepartmentDTO dto) {
		try {
			ResponseStatusDTO result = departmentService.saveDepartment(dto);

			String status = result.getResponseStatus();
			String message = result.getMessage();

			if ("FAILED".equals(status)) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMessage());
			}

			return ResponseEntity.ok(message);

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

	@RequestMapping(value = "/updateDepartment", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<?> updateDepartment(@RequestBody DepartmentDTO dto) {
		try {
			ResponseStatusDTO result = departmentService.updateDepartment(dto);

			String status = result.getResponseStatus();
			String message = result.getMessage();

			if ("FAILED".equals(status)) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMessage());
			}

			return ResponseEntity.ok(message);

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

	@RequestMapping(value = "/getDepartment", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<DepartmentDTO>> getDepartment(
			@RequestParam(value = "deptId", required = false) Long deptId) {
		try {
			List<DepartmentDTO> departments = departmentService.getDepartment(deptId);
			if (departments == null || departments.isEmpty()) {
				return ResponseEntity.ok(new ArrayList<>());
			}
			return ResponseEntity.ok(departments);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ArrayList<>());
		}
	}

	@RequestMapping(value = "/removeDepartment", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<?> removeDepartment(@RequestParam("deptId") Long deptId) {
		try {
			ResponseStatusDTO result = departmentService.removeDepartment(deptId);

			if ("FAILED".equals(result.getResponseStatus())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getMessage());
			}

			return ResponseEntity.ok(result.getMessage());

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}
}
