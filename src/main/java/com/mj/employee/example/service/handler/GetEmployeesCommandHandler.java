package com.mj.employee.example.service.handler;

import com.mj.employee.example.model.dto.command.GetEmployeesCommand;
import com.mj.employee.example.model.dto.response.GetEmployeeResponse;
import com.mj.employee.example.model.dto.response.GetEmployeesResponse;
import com.mj.employee.example.repository.EmployeeRepository;
import com.mj.microservice.core.command.CommandHandler;
import com.mj.microservice.core.model.Pagination;
import com.mj.microservice.core.utils.ConverterUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Project employee-example-ms
 * @Author Montaser Sobaih
 * @Date 29-09-2020
 */

@Component
public class GetEmployeesCommandHandler implements CommandHandler<GetEmployeesCommand, GetEmployeesResponse> {

    private final EmployeeRepository repository;

    @Autowired
    public GetEmployeesCommandHandler(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public GetEmployeesResponse handle(GetEmployeesCommand command) {
        var page = repository.findAll(command, command.getPageRequest());

        var content = page.map(entity -> ConverterUtils.convert(entity, GetEmployeeResponse.class)).getContent();
        var pagination = Pagination.from(page);
        return new GetEmployeesResponse(content, pagination);
    }
}
