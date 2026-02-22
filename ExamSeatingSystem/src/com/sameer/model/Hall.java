package com.sameer.model;

public class Hall {

    private String hallName;
    private int rows;
    private int cols;

    public Hall(String hallName, int rows, int cols) {
        this.hallName = hallName;
        this.rows = rows;
        this.cols = cols;
    }

    public String getHallName() {
        return hallName;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCols() {
        return cols;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public int getCapacity(){
        return rows * cols;
    }

    @Override
    public String toString(){
        return hallName + " | capacity: " + getCapacity() ;
    }


}
