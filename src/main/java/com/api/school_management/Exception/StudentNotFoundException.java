package com.api.school_management.Exception;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException(Long id){
        super("Alumno no encontrado con id: "+ id);
    }
}
