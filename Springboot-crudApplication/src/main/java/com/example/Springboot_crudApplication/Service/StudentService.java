package com.example.Springboot_crudApplication.Service;

import com.example.Springboot_crudApplication.DTO.createStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.createStudentResponseDto;
import com.example.Springboot_crudApplication.DTO.updateStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.updateStudentResponseDto;
import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Exception.DuplicateResourceException;
import com.example.Springboot_crudApplication.Exception.ResourceNotFoundException;
import com.example.Springboot_crudApplication.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {

    // dependency Injection
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    // method for create student
    public createStudentResponseDto createStudent(createStudentRequestDto studentRequestDto) {

        if(studentRepository.existsByEmail(studentRequestDto.getEmail())) {
            throw new DuplicateResourceException("Student with email" +
                    studentRequestDto.getEmail() + " already exists");
            }
        Student student = MapToEntity(studentRequestDto);
        Student studentResp = studentRepository.save(student);
        return MapToDto(studentResp);
    }


    //method for getstudent by id
    public createStudentResponseDto getStudent(Long id) {
        Student studentResp = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("student with id" + id + "not found"));
        return MapToDto(studentResp);
    }

    // method for getAll student
    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        // method + feild + condition
        return studentList;
    }

    // method for upadate student by id
    public updateStudentResponseDto updateStudent(Long id, updateStudentRequestDto studentReq) {
        Student existingStudent = studentRepository.
                findByIdAndDeletedIsFalse(id)
                .orElseThrow( () -> new ResourceNotFoundException("student with id" + id + "not found"));

        Student studentToSave = existingStudent;

        existingStudent.setName(studentReq.getName());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setRollno(studentReq.getRollno());
        existingStudent.setSubject(studentReq.getSubject());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());
        Student savedStudent = studentRepository.save(existingStudent);

        return mapToUpdateDto(savedStudent);

    }

    //method for deleted student by id
    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("student with id" + id + "not found"));
        studentRepository.delete(studentToBeDeleted);
    }


    //method for deleted Allstudent
//    public String deleteAllStudent(){
//        if(studentRepository.count()==0){
//            return "not found";
//        }
//        studentRepository.deleteAll();
//        return "deleted successfully";
//
//    }

    // method for  soft delete
    public void deleteStudentSoft(Long id) {

        Student studentToBeDeleted = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + id + " not found"));

        studentToBeDeleted.setDeleted(true);
        studentToBeDeleted.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(studentToBeDeleted);
    }

     private Student MapToEntity(createStudentRequestDto studentRequestDto){
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setEmail(studentRequestDto.getEmail());
        student.setRollno(studentRequestDto.getRollno());
        student.setSubject(studentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);
        return student;
     }

     private createStudentResponseDto MapToDto(Student student){
        createStudentResponseDto studentResponseDto = new createStudentResponseDto();
        studentResponseDto.setId(student.getId());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setRollno(student.getRollno());
        studentResponseDto.setSubject(student.getSubject());
        studentResponseDto.setMessage("student saved successfully");
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());
        return studentResponseDto;
     }

     private updateStudentResponseDto mapToUpdateDto(Student student){
        updateStudentResponseDto studentResponseDto = new updateStudentResponseDto();
         studentResponseDto.setId(student.getId());
         studentResponseDto.setName(student.getName());
         studentResponseDto.setAge(student.getAge());
         studentResponseDto.setEmail(student.getEmail());
         studentResponseDto.setRollno(student.getRollno());
         studentResponseDto.setSubject(student.getSubject());
         studentResponseDto.setMessage("student updated successfully");
         studentResponseDto.setUpdatedAt(student.getUpdatedAt());
         return studentResponseDto;
     }

    private boolean emailExist(String email){
        return studentRepository.existsByEmail(email);
    }

}

