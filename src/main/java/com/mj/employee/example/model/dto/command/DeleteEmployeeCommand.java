package com.mj.employee.example.model.dto.command;

import com.mj.employee.example.model.Name;
import com.mj.employee.example.model.schema.EmployeeSchema;
import com.mj.microservice.core.command.Command;
import com.mj.microservice.core.model.QueryParam;
import java.time.LocalDate;

public class DeleteEmployeeCommand extends EmployeeSchema implements Command<Boolean>, QueryParam {

    public DeleteEmployeeCommand(String id) {
        this.setId(id);
    }

    public DeleteEmployeeCommand(String id, Name name, String email, LocalDate birthDate, String speciality, String nationality, double salary) {
        super(id, name, email, birthDate, speciality, nationality, salary);
    }
}
