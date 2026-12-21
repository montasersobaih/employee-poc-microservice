package com.mj.employee.example.model.entity;

import com.mj.employee.example.model.schema.EmployeeSchema;
import com.mj.employee.example.repository.EmployeeRepository;
import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = EmployeeRepository.COLLECTION_NAME)
public class EmployeeEntity extends EmployeeSchema {

    public EmployeeEntity() {}

    public EmployeeEntity(String id, com.mj.employee.example.model.Name name, String email,
                          LocalDate birthDate, String speciality, String nationality, double salary) {
        super(id, name, email, birthDate, speciality, nationality, salary);
    }

    @Override
    @Id
    public String getId() {
        return super.getId();
    }

    @Override
    @Field("birth_date")
    public LocalDate getBirthDate() {
        return super.getBirthDate();
    }
}
