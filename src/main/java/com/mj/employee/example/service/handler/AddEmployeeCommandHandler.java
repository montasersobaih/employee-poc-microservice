package com.mj.employee.example.service.handler;

import com.mj.employee.example.enumeration.EmployeeEventAction;
import com.mj.employee.example.model.dto.command.AddEmployeeCommand;
import com.mj.employee.example.model.dto.response.AddEmployeeResponse;
import com.mj.employee.example.model.entity.EmployeeEntity;
import com.mj.employee.example.model.event.EmployeeEvent;
import com.mj.employee.example.repository.EmployeeRepository;
import com.mj.microservice.core.command.CommandHandler;
import com.mj.microservice.core.model.event.EventHeader;
import com.mj.microservice.core.service.event.EventSender;
import com.mj.microservice.core.utils.ConverterUtils;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AddEmployeeCommandHandler implements CommandHandler<AddEmployeeCommand, AddEmployeeResponse> {

    private final EmployeeRepository repository;

    private final EventSender event;

    @Autowired
    public AddEmployeeCommandHandler(EmployeeRepository repository, EventSender event) {
        this.repository = repository;
        this.event = event;
    }

    @Override
    public AddEmployeeResponse handle(AddEmployeeCommand command) {
        EmployeeEntity entity = ConverterUtils.convert(command, EmployeeEntity.class);
        entity.setCreatedBy(getClass().getSimpleName());
        entity.setCreationDate(LocalDateTime.now());

        Optional<EmployeeEntity> opSave = repository.save(entity);

        if (opSave.isPresent()) {
            EventHeader header = new EventHeader("employee-example-ms", EmployeeEventAction.ADD_NEW_EMPLOYEE);
            event.send(new EmployeeEvent(header, opSave.get()));
        }

        return opSave.map(EmployeeEntity::getId).map(AddEmployeeResponse::new).orElse(null);
    }
}
