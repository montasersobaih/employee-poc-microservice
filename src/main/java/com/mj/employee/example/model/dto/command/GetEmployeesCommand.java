package com.mj.employee.example.model.dto.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mj.employee.example.model.Name;
import com.mj.employee.example.model.dto.response.GetEmployeesResponse;
import com.mj.microservice.core.command.Command;
import com.mj.microservice.core.model.QueryParam;
import java.time.LocalDate;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import org.springframework.data.domain.PageRequest;

public class GetEmployeesCommand implements Command<GetEmployeesResponse>, QueryParam {

    private String id;

    private Name name;

    private String email;

    private LocalDate birthDate;

    private String speciality;

    private String nationality;

    private double salary;

    private int page = 1;

    private int size = 10;

    private PageRequest pageRequest;

    public GetEmployeesCommand() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    @Pattern(
            regexp = "(\\w\\d?[\\.\\_\\-]?\\w\\d?)+\\@\\w+(\\.[\\w|\\d])+",
            message = "Invalid email format")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Past(message = "Birth date should be from the past")
    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Pattern(
            regexp = "\\w+(\\s\\w)*",
            message = "Invalid speciality format")
    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    @Pattern(
            regexp = "\\w",
            message = "Invalid nationality format")
    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Positive(message = "Salary must be more than zero")
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @JsonIgnore
    public PageRequest getPageRequest() {
        return pageRequest;
    }

    public void setPageRequest(PageRequest pageRequest) {
        this.pageRequest = pageRequest;
    }
}
