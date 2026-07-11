package com.example.Springboot_crudApplication.Controller;


import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    //  autowired with student service
    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService =  studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
       Student createdStudent = studentService.createStudent(student);
       return ResponseEntity.ok(createdStudent);

    }

}
