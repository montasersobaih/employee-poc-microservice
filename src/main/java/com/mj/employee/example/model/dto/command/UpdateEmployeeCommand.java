package com.mj.employee.example.model.dto.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mj.employee.example.model.dto.response.UpdateEmployeeResponse;
import com.mj.employee.example.model.schema.EmployeeSchema;
import com.mj.microservice.core.command.Command;
import com.mj.microservice.core.model.QueryParam;

public class UpdateEmployeeCommand extends EmployeeSchema implements Command<UpdateEmployeeResponse>, QueryParam {

    @Override
    @JsonIgnore
    public String getId() {
        return super.getId();
    }
}
