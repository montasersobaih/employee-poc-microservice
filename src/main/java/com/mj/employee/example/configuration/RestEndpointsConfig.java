package com.mj.employee.example.configuration;

import com.mj.employee.example.api.employee.EmployeeRest;
import com.mj.employee.example.api.employee.EmployeeRestImpl;
import com.mj.microservice.core.command.CommandExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RestEndpointsConfig {

    @Bean
    @Autowired
    public EmployeeRest employeeRest(CommandExecutor executor) {
        return new EmployeeRestImpl(executor);
    }
}
