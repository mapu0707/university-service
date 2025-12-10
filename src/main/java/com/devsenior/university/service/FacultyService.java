package com.devsenior.university.service;

import java.util.List;

import com.devsenior.university.model.Faculty;

public interface FacultyService {

    List<Faculty> getAll();

    Faculty getByCode(Long code);

    Faculty save(Faculty faculty);

    Faculty update(Long code, Faculty faculty);

    void delete(Long code);

}
