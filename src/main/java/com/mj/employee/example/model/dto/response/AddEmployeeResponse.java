package com.mj.employee.example.model.dto.response;

public final class AddEmployeeResponse {

    private String id;

    public AddEmployeeResponse(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "NewEmployeeResponse{" +
                "id='" + id + '\'' +
                '}';
    }
}
