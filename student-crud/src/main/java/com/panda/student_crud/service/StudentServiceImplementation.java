// this class is where we write business logic i.e., CRUD flow is written by us in this class
// connect controller and repository
package com.panda.student_crud.service;

import com.panda.student_crud.entity.Student;
import com.panda.student_crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //It identifies this class contains business logic and interacts with repository layer
public class StudentServiceImplementation implements StudentService
{
    @Autowired // Spring injects the required obj automatically
    //Autowired helps in loose coupling by injecting dependencies automatically using IOC
    private StudentRepository studentRepository;
    // private because data / implementation details hidden from other classes and expose only necessary functions
    // only student service implementation should use repository internally
    @Override
    public List<Student> saveAllStudent(List<Student> student)
    {
        return studentRepository.saveAll(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id).orElse(null);
        if(existing!=null)
        {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setCourse(student.getCourse());
            existing.setPhone_no(student.getPhone_no());

            return studentRepository.save(existing);
        }
       return null;
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
