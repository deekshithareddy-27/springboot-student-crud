// purpose of this interface is to declare methods and define what operations we want
package com.panda.student_crud.service;
import com.panda.student_crud.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> saveAllStudent(List<Student> student); //internally calls StudentRepository.saveAll(Student)
    List<Student> getAllStudents(); // StudentRepository.findAll()
    Student getStudentById(Long id); // StudentRepository.findById(id).orElse(null)
    Student updateStudent(Long id , Student student); //combination of find+save
    void deleteStudent(Long id); //StudentRepository.deleteById(id)

}
