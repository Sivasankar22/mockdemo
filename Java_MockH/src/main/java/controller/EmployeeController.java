package controller;

import dto.EmployeeRequest;
import dto.EmployeeResponse;
import service.EmployeeService;
import jakarta.validation.Valid;
import service.impl.EmployeeServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
    private final EmployeeService svc;

    public EmployeeController(EmployeeService svc){ this.svc = svc; }

    @PostMapping
    public ResponseEntity<EntityModel<EmployeeResponse>> create(@Valid @RequestBody EmployeeRequest req) {
        EmployeeResponse resp = svc.create(req);
        EntityModel<EmployeeResponse> model = EntityModel.of(resp);
        model.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getById(resp.getId())).withSelfRel());
        return ResponseEntity.created(URI.create("/api/employees/" + resp.getId())).body(model);
    }

    @GetMapping("/{id}")
    public EntityModel<EmployeeResponse> getById(@PathVariable Long id) {
        EmployeeResponse resp = svc.getById(id);
        EntityModel<EmployeeResponse> model = EntityModel.of(resp);
        model.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getAll()).withRel("employees"));
        return model;
    }

    @GetMapping
    public List<EntityModel<EmployeeResponse>> getAll() {
        List<EmployeeResponse> list = svc.getAll();
        return list.stream().map(r -> {
            EntityModel<EmployeeResponse> m = EntityModel.of(r);
            m.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getById(r.getId())).withSelfRel());
            return m;
        }).collect(Collectors.toList());
    }
}
