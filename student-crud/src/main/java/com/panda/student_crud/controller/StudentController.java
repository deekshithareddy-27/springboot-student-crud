package com.panda.student_crud.controller;

import com.panda.student_crud.entity.Student;
import com.panda.student_crud.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController // Makes class handle RestAPI requests & sends JSON responses to client
@RequestMapping("/students")//Base URL for all studentAPI's & provides clean API structure
public class StudentController {
    @Autowired
    private StudentService studentService;
    //create -  a new Student
    @PostMapping // Handle post requests
    public List<Student> saveAllStudent(@RequestBody List<Student> student)
    {
        return studentService.saveAllStudent(student);
    }
    //Read - Get all students
    @GetMapping //Handle get requests
    public List<Student> getAllStudents()
    {
        return studentService.getAllStudents();
    }
    // Get - Retrieve student by Id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable long id)
    {
        return studentService.getStudentById(id);
    }
    // put - Update student by ID
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id,@RequestBody Student student)
    {
        return studentService.updateStudent(id , student);
    }
    // DELETE - delete Student by Id
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable long id)
    {
        studentService.deleteStudent(id);
        return "Student deleted successfully!";
    }
}
