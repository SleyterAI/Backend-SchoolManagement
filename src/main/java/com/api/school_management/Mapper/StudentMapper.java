package com.api.school_management.Mapper;

import com.api.school_management.Dto.StudentRequest;
import com.api.school_management.Dto.StudentResponse;
import com.api.school_management.Model.Student;
import org.apache.coyote.Response;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    //request -> entity to DB
    public Student toEntity(StudentRequest request){
        return Student.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .age(request.getAge())
                .grade(request.getGrade())
                .build();
    }

    // entity from DB -> response
    public StudentResponse toResponse(Student student){
        return StudentResponse.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .age(student.getAge())
                .grade(student.getGrade())
                .build();
    }
}
