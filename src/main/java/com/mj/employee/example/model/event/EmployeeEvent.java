package com.mj.employee.example.model.event;

import com.mj.employee.example.model.schema.EmployeeSchema;
import com.mj.microservice.core.model.event.Event;
import com.mj.microservice.core.model.event.EventHeader;

/**
 * @Project employee-example-ms
 * @Author Montaser Sobaih
 * @Date 29-09-2020
 */

public class EmployeeEvent extends Event<EmployeeSchema> {

    public EmployeeEvent(EventHeader header, EmployeeSchema body) {
        super(header, body);
    }
}
