package com.sameer.model;

public class Seat {
    private int row;
    private int column;
    private Student student;

    public Seat(int row, int column) {
        this.row = row;
        this.column = column;
        this.student = null;
    }

    public boolean isEmpty() { return student == null; }
    public void assignStudent(Student s) { this.student = s; }
    public Student getStudent() { return student; }
    public int getRow() { return row; }
    public int getColumn() { return column; }

    @Override
    public String toString() {
        String pos = "Row " + row + " Col " + column;
        return isEmpty() ? pos + " → [EMPTY]" : pos + " → " + student.getName() + " (" + student.getBranch() + ")";
    }
}