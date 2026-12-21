package com.mj.employee.example.model.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

public class UpdateEmployeeResponse {

    private boolean newRecord;

    private String id;

    public UpdateEmployeeResponse() {}

    public UpdateEmployeeResponse(boolean newRecord, String id) {
        this.newRecord = newRecord;
        this.id = id;
    }

    @JsonIgnore
    public boolean isNewRecord() {
        return newRecord;
    }

    public void setNewRecord(boolean newRecord) {
        this.newRecord = newRecord;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        UpdateEmployeeResponse that = (UpdateEmployeeResponse) o;
        return newRecord == that.newRecord && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(newRecord, id);
    }

    @Override
    public String toString() {
        return "UpdateEmployeeResponse{" +
                "newRecord=" + newRecord +
                ", id='" + id + '\'' +
                '}';
    }
}
