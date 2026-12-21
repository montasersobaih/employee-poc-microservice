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
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;

@Validated
public interface EmployeeRestValidation {

    GeneralDTO<GetEmployeesResponse> getEmployees(
            GetEmployeesCommand command,
            ServletRequest request);

    GeneralDTO<GetEmployeeResponse> getEmployee(
            String id,
            ServletRequest request
    );

    ResponseEntity<GeneralDTO<AddEmployeeResponse>> addEmployee(
            @NotNull(message = "Employee object must be not null")
            @Valid AddEmployeeCommand command,
            ServletRequest request
    );

    ResponseEntity<GeneralDTO<UpdateEmployeeResponse>> updateEmployee(
            String id,
            @NotNull(message = "Employee object must be not null")
            @Valid UpdateEmployeeCommand command,
            ServletRequest request
    );

    ResponseEntity<Void> deleteEmployees(
            String id,
            Name name,
            String email,
            LocalDate birthDate,
            String speciality,
            String nationality,
            Double salary,
            LocalDate dateFrom,
            LocalDate dateTo,
            ServletRequest request
    );

    ResponseEntity<Void> deleteEmployee(
            String id,
            ServletRequest request
    );
}
