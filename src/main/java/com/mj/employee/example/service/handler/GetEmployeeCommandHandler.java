package com.mj.employee.example.service.handler;

import com.mj.employee.example.model.dto.command.GetEmployeeCommand;
import com.mj.employee.example.model.dto.response.GetEmployeeResponse;
import com.mj.employee.example.repository.EmployeeRepository;
import com.mj.microservice.core.command.CommandHandler;
import com.mj.microservice.core.exception.TechnicalException;
import com.mj.microservice.core.utils.ConverterUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Project employee-example-ms
 * @Author Montaser Sobaih
 * @Date 29-09-2020
 */

@Component
public class GetEmployeeCommandHandler implements CommandHandler<GetEmployeeCommand, GetEmployeeResponse> {

    private final EmployeeRepository repository;

    @Autowired
    public GetEmployeeCommandHandler(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public GetEmployeeResponse handle(GetEmployeeCommand command) {
        return repository.findById(command.getId())
                .map(entity -> ConverterUtils.convert(entity, GetEmployeeResponse.class))
                .orElseThrow(TechnicalException::new);
    }
}
