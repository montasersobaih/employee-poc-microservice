package com.mj.employee.example.service.handler;

import com.mj.employee.example.enumeration.EmployeeEventAction;
import com.mj.employee.example.model.dto.command.UpdateEmployeeCommand;
import com.mj.employee.example.model.dto.response.UpdateEmployeeResponse;
import com.mj.employee.example.model.entity.EmployeeEntity;
import com.mj.employee.example.model.event.EmployeeEvent;
import com.mj.employee.example.repository.EmployeeRepository;
import com.mj.microservice.core.command.CommandHandler;
import com.mj.microservice.core.model.event.EventHeader;
import com.mj.microservice.core.service.event.EventSender;
import com.mj.microservice.core.utils.ConverterUtils;
import com.mj.microservice.core.utils.ObjectUtil;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UpdateEmployeeCommandHandler implements CommandHandler<UpdateEmployeeCommand, UpdateEmployeeResponse> {

    private final String maintainedBy = getClass().getSimpleName(); // temporary

    private final EmployeeRepository repository;

    private final EventSender eventSender;

    @Autowired
    public UpdateEmployeeCommandHandler(EmployeeRepository repository, EventSender eventSender) {
        this.repository = repository;
        this.eventSender = eventSender;
    }

    @Override
    public UpdateEmployeeResponse handle(UpdateEmployeeCommand command) {
        Optional<EmployeeEntity> opEmp = repository.find(command);

        EmployeeEventAction eventAction;
        EmployeeEntity entity;
        if (opEmp.isPresent()) {
            entity = opEmp.get();

            String empId = entity.getId();
            ObjectUtil.copy(command, entity, false);
            entity.setId(empId);

            entity.setLastUpdatedBy(maintainedBy);
            entity.setLastUpdatedDate(LocalDateTime.now());

            eventAction = EmployeeEventAction.UPDATE_EXIST_EMPLOYEE;
        } else {
            entity = ConverterUtils.convert(command, EmployeeEntity.class);
            entity.setCreatedBy(maintainedBy);
            entity.setCreationDate(LocalDateTime.now());

            eventAction = EmployeeEventAction.ADD_NEW_EMPLOYEE;
        }

        Optional<EmployeeEntity> opResult = repository.save(entity);
        String empId = opResult.map(EmployeeEntity::getId).orElse(null);
        // String profileId = opResult.map(GeneralAggregation::getProfileId).orElse(null);

        if (opResult.isPresent()) {
            EventHeader header = new EventHeader("employee-poc-ms", eventAction);
            eventSender.send(new EmployeeEvent(header, opResult.get()));
        }

        return new UpdateEmployeeResponse(opEmp.isEmpty(), empId);
    }
}
