package com.example.Springboot_crudApplication.Service;

import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Repository.StudentRepository;
import org.springframework.stereotype.Service;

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
    public Student createStudent(Student studentReq) {
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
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
    public Student updateStudent(Long id,Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }
       Student studentToSave = existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setRollno(studentReq.getRollno());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setDeleted(false);
        return  studentRepository.save(studentToSave);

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



}

