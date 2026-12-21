package com.mj.employee.example.model.schema;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.mj.employee.example.model.Name;
import com.mj.employee.example.model.Submission;
import java.time.LocalDate;
import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;

@Validated
public abstract class EmployeeSchema extends Submission {

    private String id;

    @Valid
    @JsonUnwrapped
    @NotNull(message = "Name is required")
    private Name name;

    @NotNull(message = "Email Address is required")
    @NotEmpty(message = "Email Address should not be empty")
    @NotBlank(message = "Email Address should not be blank")
    @Pattern(regexp = "(\\w\\d?[\\.\\_\\-]?\\w\\d?)+\\@\\w+(\\.[\\w|\\d])+", message = "Invalid email format")
    private String email;

    @JsonProperty("birth_date")
    @NotNull(message = "Birth date is required")
    @NotEmpty(message = "Birth date should not be empty")
    @NotBlank(message = "Birth date should not be blank")
    @Past(message = "Birth date should be from the past")
    private LocalDate birthDate;

    @NotNull(message = "Speciality is required")
    @NotEmpty(message = "Speciality should not be empty")
    @NotBlank(message = "Speciality should not be blank")
    @Pattern(regexp = "\\w+(\\s\\w)*", message = "Invalid speciality format")
    private String speciality;

    @NotNull(message = "Nationality is required")
    @NotEmpty(message = "Nationality should not be empty")
    @NotBlank(message = "Nationality should not be blank")
    @Pattern(regexp = "\\w", message = "Invalid nationality format")
    private String nationality;

    @Positive(message = "Salary must be more than zero")
    private double salary;

    public EmployeeSchema() {}

    public EmployeeSchema(String id, Name name, String email, LocalDate birthDate, String speciality, String nationality, double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.speciality = speciality;
        this.nationality = nationality;
        this.salary = salary;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }

        EmployeeSchema that = (EmployeeSchema) o;
        return Double.compare(that.salary, salary) == 0 &&
                Objects.equals(id, that.id) &&
                Objects.equals(name, that.name) &&
                Objects.equals(email, that.email) &&
                Objects.equals(birthDate, that.birthDate) &&
                Objects.equals(speciality, that.speciality) &&
                Objects.equals(nationality, that.nationality);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, name, email, birthDate, speciality, nationality, salary);
    }
}
