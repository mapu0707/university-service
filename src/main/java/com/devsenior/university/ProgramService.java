package com.devsenior.university;

import java.util.List;

import com.devsenior.university.model.CreateProgramRequest;
import com.devsenior.university.model.Program;

public interface ProgramService {

    List<Program> getAllByFaculty(Long code);

    Program getByCode(Long code);
    
    Program create(CreateProgramRequest program);

    Program update(Long code, Program program);

    Program modifyActive(Long code, String action);

}
