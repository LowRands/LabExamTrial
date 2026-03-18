package org.example.labexamtrial.exception;

public class BookingConflict extends RuntimeException{
    public BookingConflict(String message){
        super(message);
    }
}
