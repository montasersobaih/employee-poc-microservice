package com.mj.employee.example.api.employee;

import com.mj.employee.example.model.Name;
import com.mj.employee.example.model.dto.command.AddEmployeeCommand;
import com.mj.employee.example.model.dto.command.GetEmployeesCommand;
import com.mj.employee.example.model.dto.command.UpdateEmployeeCommand;
import com.mj.employee.example.model.dto.response.AddEmployeeResponse;
import com.mj.employee.example.model.dto.response.GetEmployeeResponse;
import com.mj.employee.example.model.dto.response.GetEmployeesResponse;
import com.mj.employee.example.model.dto.response.UpdateEmployeeResponse;
import com.mj.microservice.core.model.dto.GeneralDTO;
import java.time.LocalDate;
import javax.servlet.ServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/employees", produces = MediaType.APPLICATION_JSON_VALUE)
public interface EmployeeRest extends EmployeeRestValidation {

    @Override
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    GeneralDTO<GetEmployeesResponse> getEmployees(
            @ModelAttribute GetEmployeesCommand command,
            ServletRequest request
    );

    @Override
    @GetMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    GeneralDTO<GetEmployeeResponse> getEmployee(
            @PathVariable("id") String id,
            ServletRequest request
    );


    @Override
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<GeneralDTO<AddEmployeeResponse>> addEmployee(
            @RequestBody AddEmployeeCommand command,
            ServletRequest request
    );


    @Override
    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<GeneralDTO<UpdateEmployeeResponse>> updateEmployee(
            @PathVariable("id") String id,
            @RequestBody UpdateEmployeeCommand command,
            ServletRequest request
    );

    @Override
    @DeleteMapping
    ResponseEntity<Void> deleteEmployees(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) Name name,
            @RequestParam(required = false) String email,
            @RequestParam(name = "birth-date", required = false) LocalDate birthDate,
            @RequestParam(required = false) String speciality,
            @RequestParam(required = false) String nationality,
            @RequestParam(required = false) Double salary,
            @RequestParam(name = "date-from", required = false) LocalDate dateFrom,
            @RequestParam(name = "date-to", required = false) LocalDate dateTo,
            ServletRequest request
    );


    @Override
    @DeleteMapping(path = "/{id}")
    ResponseEntity<Void> deleteEmployee(
            @PathVariable("id") String id,
            ServletRequest request
    );
}
