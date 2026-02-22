package com.sameer.model;

public class Student {

    private String name;
    private String studentId;
    private String branch;
    private int year;

    public Student(String name, String studentId, String branch, int year) {
        this.name = name;
        this.studentId = studentId;
        this.branch = branch;
        this.year = year;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return studentId + " | " + name + " | " + branch + " | " + year;
    }

}
