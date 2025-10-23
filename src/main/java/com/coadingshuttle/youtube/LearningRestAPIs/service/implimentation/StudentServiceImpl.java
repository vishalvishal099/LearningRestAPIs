package com.coadingshuttle.youtube.LearningRestAPIs.service.implimentation;

import com.coadingshuttle.youtube.LearningRestAPIs.dto.AddStudentRequestDto;
import com.coadingshuttle.youtube.LearningRestAPIs.dto.StudentDTO;
import com.coadingshuttle.youtube.LearningRestAPIs.entity.Student;
import com.coadingshuttle.youtube.LearningRestAPIs.repository.StudentRepository;
import com.coadingshuttle.youtube.LearningRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;


@Service
@RequiredArgsConstructor

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();

/*
        List<StudentDTO> studentDTOList = new ArrayList<>();
        for(Student student : students){
            StudentDTO studentDTO = new StudentDTO(student.getId(),student.getName(),student.getEmail());
            studentDTOList.add(studentDTO);
        }

*/
        return students
                .stream().
                map(student -> new StudentDTO(student.getId(), student.getName(), student.getEmail())).toList();
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID " + id));
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student savedStudent = studentRepository.save(newStudent);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with ID " + id);
        }
            studentRepository.deleteById(id);
    }

    @Override
    public StudentDTO updatedStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID " + id));
        modelMapper.map(addStudentRequestDto, student);
       student =  studentRepository.save(student);
        return  modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID " + id));
        updates.forEach((key, value) -> {
            switch (key) {
                case "name":student.setName(value.toString());
                    break;
                case "email":student.setEmail(value.toString());
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported please re-check it ");
            }
        });
        Student  studentSaved=  studentRepository.save(student);
        return  modelMapper.map(studentSaved, StudentDTO.class);
    }

}
