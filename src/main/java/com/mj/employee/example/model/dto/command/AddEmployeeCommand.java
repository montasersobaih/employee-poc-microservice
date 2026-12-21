package com.mj.employee.example.model.dto.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mj.employee.example.model.dto.response.AddEmployeeResponse;
import com.mj.employee.example.model.schema.EmployeeSchema;
import com.mj.microservice.core.command.Command;
import java.time.LocalDateTime;

public final class AddEmployeeCommand extends EmployeeSchema implements Command<AddEmployeeResponse> {

    public AddEmployeeCommand() {}

    @Override
    @JsonIgnore
    public String getId() {
        return super.getId();
    }

    @Override
    @JsonIgnore
    public String getCreatedBy() {
        return super.getCreatedBy();
    }

    @Override
    @JsonIgnore
    public LocalDateTime getCreationDate() {
        return super.getCreationDate();
    }

    @Override
    @JsonIgnore
    public String getLastUpdatedBy() {
        return super.getLastUpdatedBy();
    }

    @Override
    @JsonIgnore
    public LocalDateTime getLastUpdatedDate() {
        return super.getLastUpdatedDate();
    }

    @Override
    @JsonIgnore
    public boolean isActive() {
        return super.isActive();
    }
}
