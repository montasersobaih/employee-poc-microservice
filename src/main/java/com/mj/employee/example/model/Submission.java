package com.mj.employee.example.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.Objects;

public class Submission {

    private String createdBy;

    private LocalDateTime creationDate;

    private String lastUpdatedBy;

    private LocalDateTime lastUpdatedDate;

    private boolean active;

    public Submission() {}

    public Submission(String createdBy, LocalDateTime creationDate) {
        this.createdBy = createdBy;
        this.creationDate = creationDate;
    }

    public Submission(Submission submission) {
        this.createdBy = submission.getCreatedBy();
        this.creationDate = submission.getCreationDate();
        this.lastUpdatedBy = submission.getLastUpdatedBy();
        this.lastUpdatedDate = submission.getLastUpdatedDate();
        this.active = submission.isActive();
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    public LocalDateTime getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    public void setLastUpdatedDate(LocalDateTime lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {return true;}
        if (o == null || getClass() != o.getClass()) {return false;}
        Submission submission = (Submission) o;
        return active == submission.active &&
                Objects.equals(createdBy, submission.createdBy) &&
                Objects.equals(creationDate, submission.creationDate) &&
                Objects.equals(lastUpdatedBy, submission.lastUpdatedBy) &&
                Objects.equals(lastUpdatedDate, submission.lastUpdatedDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(createdBy, creationDate, lastUpdatedBy, lastUpdatedDate, active);
    }
}
