package com.coadingshuttle.youtube.LearningRestAPIs.controller;

import com.coadingshuttle.youtube.LearningRestAPIs.dto.AddStudentRequestDto;
import com.coadingshuttle.youtube.LearningRestAPIs.dto.StudentDTO;
import com.coadingshuttle.youtube.LearningRestAPIs.entity.Student;
import com.coadingshuttle.youtube.LearningRestAPIs.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")

public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudent() {
        return ResponseEntity.ok(studentService.getAllStudents())  ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        return  ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
     return  ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentDTO> deleteStudentById(@PathVariable Long id) {
      studentService.deleteStudentById(id);
      return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto) {
        return  ResponseEntity.ok(studentService.updatedStudent(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
            return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
        }
}
