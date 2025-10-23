package com.coadingshuttle.youtube.LearningRestAPIs.service;

import com.coadingshuttle.youtube.LearningRestAPIs.dto.AddStudentRequestDto;
import com.coadingshuttle.youtube.LearningRestAPIs.dto.StudentDTO;

import java.util.List;
import java.util.Map;


public interface StudentService {

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

    StudentDTO createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDTO updatedStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDTO updatePartialStudent(Long id, Map<String, Object> updates);


}
