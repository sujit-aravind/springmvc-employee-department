package com.controller;

import java.util.ArrayList;
import java.util.List;

import com.dto.EmployeeDTO;
import com.dto.ResponseStatusDTO;
import com.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rest/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@RequestMapping(value = "/saveEmployee", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<?> saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
		try {
			ResponseStatusDTO result = employeeService.saveEmployee(employeeDTO);

			if ("FAILED".equals(result.getResponseStatus())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMessage());
			}

			return ResponseEntity.ok(result.getMessage());

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

	@RequestMapping(value = "/updateEmployee", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<?> updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
		try {
			ResponseStatusDTO result = employeeService.updateEmployee(employeeDTO);

			if ("FAILED".equals(result.getResponseStatus())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMessage());
			}

			return ResponseEntity.ok(result.getMessage());

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

	@RequestMapping(value = "/getEmployee", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<?> getEmployee(@RequestParam(value = "empId", required = false) Long empId) {
		try {
			List<EmployeeDTO> employees = employeeService.getEmployee(empId);

			if (employees == null || employees.isEmpty()) {
				return ResponseEntity.ok(new ArrayList<>());
			}

			return ResponseEntity.ok(employees);

		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

	@RequestMapping(value = "/removeEmployee", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<?> removeEmployee(@RequestParam("empId") Long empId) {
		try {
			ResponseStatusDTO result = employeeService.removeEmployee(empId);

			if ("FAILED".equals(result.getResponseStatus())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMessage());
			}

			return ResponseEntity.ok(result.getMessage());
		} catch (Exception ex) {
			String error = "An unexpected error occurred: " + ex.getMessage();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		}
	}

}
