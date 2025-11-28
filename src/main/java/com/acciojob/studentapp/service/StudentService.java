package com.acciojob.studentapp.service;

import com.acciojob.studentapp.dto.StudentCreateDTO;
import com.acciojob.studentapp.dto.StudentResponseDTO;
import com.acciojob.studentapp.entity.Student;
import com.acciojob.studentapp.repository.StudentDAO;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    
    private StudentDAO dao;
    
    public StudentService(StudentDAO dao){
        this.dao = dao;
    }

    public StudentResponseDTO createStudent(StudentCreateDTO req) {

        Student entity = new Student(req.getName(), req.getAge(), req.getEmail());
        Student savedStu = dao.save(entity);
        return toDto(savedStu);
    }

    public @Nullable List<StudentResponseDTO> getAllStudents() {
        return dao.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    private StudentResponseDTO toDto(Student savedStu) {
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(savedStu.getId(), savedStu.getName(), savedStu.getAge(), savedStu.getEmail());
        return studentResponseDTO;
    }

    public StudentResponseDTO getStudentById(long id) {
        Student stu = dao.findById(id).orElse(null);
        return (stu != null) ? toDto(stu) : null;

    }

    public StudentResponseDTO updateStudent(long id, StudentCreateDTO req) {
        Student stu = dao.findById(id).orElse(null);
        if(stu == null) return null;

        stu.setName(req.getName());
        stu.setAge(req.getAge());
        stu.setEmail(req.getEmail());

        Student updated = dao.save(stu);

        return toDto(updated);
    }

    public void deleteStudent(long id) {
        dao.deleteById(id);
    }
}
