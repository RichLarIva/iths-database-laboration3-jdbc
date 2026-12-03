package tech.larssonivarsson.richard.model;

import java.time.LocalDate;
import java.util.Objects;

public class Person {
    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    public Person(Integer id, String firstName, String lastName, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = Objects.requireNonNull(firstName, "firstName must not be null");
        this.lastName = Objects.requireNonNull(lastName, "lastName must not be null");
        this.dob = dob;
        this.income = income;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return "id: " + id + "\n\tFull Name: " + firstName + " " + lastName +"\n\tDate of birth: " + dob + "\n\tIncome: " + income + "\n";
    }
}
