package com.acciojob.studentapp.controller;

import com.acciojob.studentapp.dto.StudentCreateDTO;
import com.acciojob.studentapp.dto.StudentResponseDTO;
import com.acciojob.studentapp.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService svc;

    public StudentController(StudentService svc) {
        this.svc = svc;
    }


    //post api
    @PostMapping("/addStudent")
    public ResponseEntity<StudentResponseDTO> create(@RequestBody StudentCreateDTO req) {

        StudentResponseDTO res = svc.createStudent(req);
        return ResponseEntity.ok(res);
    }
    //get api
    @GetMapping("/allStudents")
    public ResponseEntity<List<StudentResponseDTO>> allStudents(){
        return ResponseEntity.ok(svc.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudent(@PathVariable long id) {
        StudentResponseDTO res = svc.getStudentById(id);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> update(@PathVariable long id, @RequestBody StudentCreateDTO req) {
        StudentResponseDTO res = svc.updateStudent(id, req);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> delete(@PathVariable long id) {
        svc.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }












}
