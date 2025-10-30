package service.impl;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import dto.EmployeeRequest;
import dto.EmployeeResponse;
import event.EmployeeEvent;
import exception.ResourceNotFoundException;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
private final EmployeeRepository repo;
private final EmployeeEvent event;
public EmployeeServiceImpl(EmployeeRepository repo, EmployeeEvent event) {
    this.repo = repo; this.event = event;
}
@Override 
public EmployeeResponse create(EmployeeRequest request) {
	Employee e = new Employee(request.getFirstName(),request.getLastName(),request.getEmail(),request.getRole());
	Employee saved = repo.save(e);
	event.sendEmployeeCreatedEvent(saved);
	return map(saved);
}

private EmployeeResponse map(Employee e) {
	EmployeeResponse r = new EmployeeResponse();
    r.setId(e.getId());
    r.setFirstName(e.getFirstName());
    r.setLastName(e.getLastName());
    r.setEmail(e.getEmail());
    r.setRole(e.getRole());
	return r;
}
@Override
public EmployeeResponse getById(Long id) {
     Employee e = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found: " + id));
	return map(e);
}
@Override
public List<EmployeeResponse> getAll() {
	
	return repo.findAll().stream().map(this::map).collect(Collectors.toList());
}
}
