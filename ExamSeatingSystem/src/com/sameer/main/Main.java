package com.sameer.main;

import com.sameer.model.Hall;
import com.sameer.model.Seat;
import com.sameer.model.Student;
import com.sameer.service.SeatingService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {
        Hall hall = new Hall("HALL 1",3,4);
        SeatingService service = new SeatingService(hall);
        Scanner scanner = new Scanner(System.in);



        while (true) {
            System.out.println("   WELCOME TO SEAT ARRANGE SYSTEM !!!!  ");
            System.out.println("   Following Operations are Available !!! ");
            System.out.println("1. Assign Seat");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display Seats");
            System.out.println("5. Check Hall Full");
            System.out.println("6. Exit");

            int choice = 0;
            try {
                System.out.println("Enter your choice");
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Input must in Numbers only ");
                scanner.next();
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter name");
                    String name = scanner.next();
                    System.out.println("Enter Student ID");
                    String id = scanner.next();
                    System.out.println("Enter Student Branch");
                    String branch = scanner.next();
                    System.out.println("Enter Student year");
                    int year = 0;
                    try {
                        year = scanner.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Use only Numbers ");
                        scanner.next();
                    }

                    Student student = new Student(name, id, branch, year);
                    try{
                        boolean result = service.assignSeat(student);
                        if (result) {
                            System.out.println("Assign Seat Successfully");
                        } else {
                            System.out.println("No Seat Available");
                        }
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("Enter Student Id");
                    String studentId = scanner.next();
                    Student student1 = new Student(null, studentId, null, 0);
                    try{
                        boolean resultOfRemoveStudent = service.removeStudent(student1);
                        if (resultOfRemoveStudent) {
                            System.out.println("Student Removed Successfully");
                        } else {
                            System.out.println("Student Not Found");
                        }
                    }catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Enter Student Id");
                    String studentIdInSearch = scanner.next();
                    Student studentSearch = new Student(null, studentIdInSearch, null, 0);
                    try{
                        Seat seat = service.searchStudent(studentSearch);
                        if (seat != null) {
                            System.out.println("Student found at seat: " + seat);
                        } else {
                            System.out.println("Student not found");
                        }
                    }catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }


                    break;
                case 4:
                    System.out.println("  Displaying Seats !!!");
                    service.displaySeats();
                    break;
                case 5:
                    System.out.println(" Checking HALL Is FULL or NOT !!! ");
                    boolean isHallFull = service.isHallFull();
                    if (isHallFull) {
                        System.out.println("HALL is Full");
                    } else {
                        System.out.println("HALL is not Full");
                    }
                    break;
                case 6:
                    System.out.println(" THANKS for your TIME !!! ");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid Choice 1-6 only !!!");
                    break;
            }


        }




    }

}
