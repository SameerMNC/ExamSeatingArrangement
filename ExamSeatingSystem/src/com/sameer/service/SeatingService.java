package com.sameer.service;

import com.sameer.model.Hall;
import com.sameer.model.Seat;
import com.sameer.model.Student;

public class SeatingService {

    private final Hall hall;
    private final Seat[][] seats;

    public SeatingService(Hall hall){
        this.hall = hall;
        this.seats =new Seat[hall.getRows()][hall.getCols()];
        initializeSeats();
    }

    public void initializeSeats(){
        for (int i = 0;i< seats.length;i++){
            for (int j = 0;j<seats[i].length;j++){
                seats[i][j] = new Seat(i+1,j+1);
            }
        }
    }

    public boolean hasConflict(Student student,int row,int col){

        if(col>0 && !seats[row][col-1].isEmpty()){
            if (seats[row][col-1].getStudent().getBranch().equals(student.getBranch())){
                return true;
            }
        }

        if((col<seats[row].length-1) && !seats[row][col+1].isEmpty()){
            if(seats[row][col+1].getStudent().getBranch().equals(student.getBranch())){
                return true;
            }
        }

        if(row>0 && !seats[row-1][col].isEmpty()){
            if (seats[row-1][col].getStudent().getBranch().equals(student.getBranch())){
                return true;
            }
        }

        if (row<seats.length-1 && !seats[row+1][col].isEmpty()){
            if (seats[row+1][col].getStudent().getBranch().equals(student.getBranch())){
                return true;
            }
        }
        return  false;
    }

    public boolean assignSeat(Student student) throws IllegalArgumentException{
        int rows = hall.getRows();
        int cols = hall.getCols();
        if (student == null){
            throw new IllegalArgumentException("Student can't be null");
        }
        for (int i = 0;i < rows; i++){
            for (int j = 0;j<cols;j++){
                if (seats[i][j].isEmpty()){
                    if (!hasConflict(student,i,j)){
                        seats[i][j].assignStudent(student);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void displaySeats(){
        int rows = hall.getRows();
        int cols = hall.getCols();

        for (int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(seats[i][j].isEmpty()){
                    System.out.print(" Empty ");
                }else{
                    System.out.print(seats[i][j].getStudent());
                }
            }
            System.out.println();
        }
    }

    public boolean removeStudent(Student student)throws IllegalArgumentException {
        int rows = hall.getRows();
        int cols = hall.getCols();
        if (student == null){
            throw new IllegalArgumentException("Student can't be null");
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!seats[i][j].isEmpty()){
                    if (seats[i][j].getStudent().getStudentId().equals(student.getStudentId())){
                        seats[i][j].assignStudent(null);
                        return true;
                    }
                }
            }
        }
        return false;
    }


    public Seat searchStudent(Student student)throws IllegalArgumentException{

        int rows = hall.getRows();
        int cols = hall.getCols();
        if (student == null){
            throw new IllegalArgumentException("Student can't be null");
        }

        for (int i =0;i<rows;i++){
            for (int j=0;j<cols;j++){
                if(!seats[i][j].isEmpty()){
                    if (seats[i][j].getStudent().getStudentId().equals(student.getStudentId())){
                        return seats[i][j];
                    }
                }
            }
        }

        return null;
    }

    public boolean isHallFull(){
        int rows = hall.getRows();
        int cols = hall.getCols();

        for (int i =0;i<rows;i++){
            for (int j = 0;j<cols;j++){
                if (seats[i][j].isEmpty()){
                    return false;
                }
            }
        }
        return true;
    }


}
