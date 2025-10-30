package service;

import java.beans.JavaBean;
import java.util.List;

import dto.EmployeeRequest;
import dto.EmployeeResponse;
@JavaBean
public interface EmployeeService {
	 EmployeeResponse create(EmployeeRequest request);
	    EmployeeResponse getById(Long id);
	    List<EmployeeResponse> getAll();
}
