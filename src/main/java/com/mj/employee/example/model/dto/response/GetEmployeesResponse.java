package com.mj.employee.example.model.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mj.microservice.core.model.Pagination;
import java.util.List;

@JsonIgnoreProperties("pagination")
public final class GetEmployeesResponse {

    private final List<GetEmployeeResponse> employees;

    private final Pagination pagination;

    public GetEmployeesResponse(List<GetEmployeeResponse> employees, Pagination pagination) {
        this.employees = employees;
        this.pagination = pagination;
    }

    public List<GetEmployeeResponse> getEmployees() {
        return employees;
    }

    public Pagination getPagination() {
        return pagination;
    }
}
