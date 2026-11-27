package service;

import java.util.List;
 
import java.util.Map;

import dto.AddStudentRequestDto;
import dto.StudentDto;

public interface StudentService {

    List<StudentDto> getAllStudents();
 
    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Long id);
	
	StudentDto UpdateStudent(Long id,AddStudentRequestDto addStudentRequestDto);
	   StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
