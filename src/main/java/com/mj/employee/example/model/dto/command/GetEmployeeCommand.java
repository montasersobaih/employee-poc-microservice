package com.mj.employee.example.model.dto.command;

import com.mj.employee.example.model.dto.response.GetEmployeeResponse;
import com.mj.microservice.core.command.Command;

public final class GetEmployeeCommand implements Command<GetEmployeeResponse> {

    private final String id;

    public GetEmployeeCommand(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
