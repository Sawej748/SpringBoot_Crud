package com.example.Springboot_crudApplication.Service;

import com.example.Springboot_crudApplication.DTO.createStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.createStudentResponseDto;
import com.example.Springboot_crudApplication.DTO.updateStudentRequestDto;
import com.example.Springboot_crudApplication.DTO.updateStudentResponseDto;
import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    // dependency Injection
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    // method for create student
    public createStudentResponseDto createStudent(createStudentRequestDto studentRequestDto) {

        Student student = MapToEntity(studentRequestDto);

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Student studentResp = studentRepository.save(student);
        return MapToDto(studentResp);
    }

    //method for getstudent by id
    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if (studentResp.isPresent()) {
            return studentResp.get();
        }
            return null;
    }

    // method for getAll student
    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        // method + feild + condition
        return studentList;
    }

    // method for upadate student by id
    public updateStudentResponseDto updateStudent(Long id, updateStudentRequestDto studentReq) {
        Optional<Student> existingStudent = studentRepository.
                findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setRollno(studentReq.getRollno());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());
        Student savedStudent = studentRepository.save(studentToSave);

        return mapToUpdateDto(savedStudent);

    }

    //method for deleted student by id
    public String deleteStudent(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return "deleted successfully";
        }
        return "not found";
    }

    //method for deleted Allstudent
    public String deleteAllStudent(){
        if(studentRepository.count()==0){
            return "not found";
        }
        studentRepository.deleteAll();
        return "deleted successfully";

    }

    // method for  soft delete
    public boolean deleteStudentSoft(Long id){

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);


        if(existingStudent.isEmpty()){
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;
    }

     private Student MapToEntity(createStudentRequestDto studentRequestDto){
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setEmail(studentRequestDto.getEmail());
        student.setRollno(studentRequestDto.getRollno());
        student.setSubject(studentRequestDto.getSubject());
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


}

