package com.spring.lab.testing.dto;

public class ScholarTranscriptResponse {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private int cohortYear;
    private SubjectBreakdown subjectBreakdown;

    public ScholarTranscriptResponse() {
    }

    public ScholarTranscriptResponse(Integer id, String firstName, String lastName, String email, int cohortYear, SubjectBreakdown subjectBreakdown) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.cohortYear = cohortYear;
        this.subjectBreakdown = subjectBreakdown;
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

    public SubjectBreakdown getSubjectBreakdown() {
        return subjectBreakdown;
    }

    public void setSubjectBreakdown(SubjectBreakdown subjectBreakdown) {
        this.subjectBreakdown = subjectBreakdown;
    }
}
