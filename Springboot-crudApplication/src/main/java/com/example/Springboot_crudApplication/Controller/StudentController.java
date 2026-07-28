package com.example.Springboot_crudApplication.Controller;


import com.example.Springboot_crudApplication.DTO.createStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.createStudentResponseDto;
import com.example.Springboot_crudApplication.DTO.updateStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.updateStudentResponseDto;
import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    //  dependency injection
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // for create student
    @PostMapping
    public ResponseEntity<createStudentResponseDto> createStudent(
            @Valid @RequestBody createStudentRequestDto studentRequestDto) {
        createStudentResponseDto createdStudent = studentService.createStudent(studentRequestDto);
        return ResponseEntity.ok(createdStudent);
    }

    // for get(read) student by id --> findById
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student studentResp = studentService.getStudent(id);
        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }


    // for get(read) Allstudent --> finAll
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentService.getAllStudent();
        if (studentList == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    // for put(Update) student by id--->updateById
    @PutMapping("/{id}")
    public ResponseEntity<updateStudentResponseDto> updateStudent(
                 @PathVariable Long id, @RequestBody updateStudentRequestDto studentReq) {

        updateStudentResponseDto studentResp = studentService.updateStudent(id, studentReq);
        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    // for delete student by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String response  = studentService.deleteStudent(id);
        if(response.equals("deleted successfully")){
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

//    @DeleteMapping
//    public ResponseEntity<String> deleteAllStudent() {
//        String response = studentService.deleteAllStudent();
//        if (response.equals("deleted successfully")) {
//            return ResponseEntity.ok(response);
//        }
//        return ResponseEntity.notFound().build();
//
//    }

    @PatchMapping("deleted-soft/{id}")
    public ResponseEntity<Boolean> deleteStudentSoft(@PathVariable Long id){
        boolean isDeleted =  studentService.deleteStudentSoft(id);
               if(!isDeleted){
               return ResponseEntity.notFound().build();
        }

          return ResponseEntity.ok(true);
    }

    }



