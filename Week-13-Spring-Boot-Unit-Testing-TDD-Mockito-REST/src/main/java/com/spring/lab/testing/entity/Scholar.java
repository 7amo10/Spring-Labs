package com.spring.lab.testing.entity;

import jakarta.persistence.*;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "scholars")
@Component("scholarPrototype")
@Scope("prototype")
public class Scholar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "cohort_year", nullable = false)
    private int cohortYear = 2026;

    public Scholar() {
    }

    public Scholar(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Scholar(String firstName, String lastName, String email, int cohortYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.cohortYear = cohortYear;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCohortYear() {
        return cohortYear;
    }

    public void setCohortYear(int cohortYear) {
        this.cohortYear = cohortYear;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
