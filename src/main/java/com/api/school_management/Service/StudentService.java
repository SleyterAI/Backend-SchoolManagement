package com.api.school_management.Service;


import com.api.school_management.Dto.StudentRequest;
import com.api.school_management.Dto.StudentResponse;


import java.util.List;


//Controller works with this interface
public interface StudentService {

    List<StudentResponse> getAllStudents();
    StudentResponse getStudentById(Long id);
    StudentResponse createStudent(StudentRequest request);
    StudentResponse updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id);
}
