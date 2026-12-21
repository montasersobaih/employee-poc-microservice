package com.mj.employee.example.model;

import java.util.Objects;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class Name {

    @NotNull(message = "First name is required")
    @NotBlank(message = "First name should not be blank")
    @NotEmpty(message = "First name should not be empty")
    @Pattern(regexp = "\\w+(\\s\\w)*", message = "Invalid name format")
    private String firstName;

    @NotNull(message = "Second name is required")
    @NotBlank(message = "Second name should not be blank")
    @NotEmpty(message = "Second name should not be empty")
    @Pattern(regexp = "\\w+(\\s\\w)*", message = "Invalid name format")
    private String secondName;

    @NotNull(message = "Third name is required")
    @NotBlank(message = "Third name should not be blank")
    @NotEmpty(message = "Third name should not be empty")
    @Pattern(regexp = "\\w+(\\s\\w)*", message = "Invalid name format")
    private String thirdName;

    @NotNull(message = "Fourth name is required")
    @NotBlank(message = "Fourth name should not be blank")
    @NotEmpty(message = "Fourth name should not be empty")
    @Pattern(regexp = "\\w+(\\s\\w)*", message = "Invalid name format")
    private String fourthName;

    public Name() {}

    public Name(String firstName, String secondName, String thirdName, String fourthName) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.thirdName = thirdName;
        this.fourthName = fourthName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getThirdName() {
        return thirdName;
    }

    public void setThirdName(String thirdName) {
        this.thirdName = thirdName;
    }

    public String getFourthName() {
        return fourthName;
    }

    public void setFourthName(String fourthName) {
        this.fourthName = fourthName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {return true;}
        if (o == null || getClass() != o.getClass()) {return false;}
        Name name = (Name) o;
        return Objects.equals(firstName, name.firstName) &&
                Objects.equals(secondName, name.secondName) &&
                Objects.equals(thirdName, name.thirdName) &&
                Objects.equals(fourthName, name.fourthName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, secondName, thirdName, fourthName);
    }

    @Override
    public String toString() {
        return "Name{" +
                "firstName='" + firstName + '\'' +
                ", secondName='" + secondName + '\'' +
                ", thirdName='" + thirdName + '\'' +
                ", fourthName='" + fourthName + '\'' +
                '}';
    }
}
