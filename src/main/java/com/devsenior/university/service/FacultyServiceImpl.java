package com.devsenior.university.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.university.model.Faculty;

@Service
public class FacultyServiceImpl implements FacultyService{

    private List<Faculty> faculties = new ArrayList<>();

    @Override
    public List<Faculty> getAll() {
        return faculties;
    }

    @Override
    public Faculty getByCode(Long code) {
        return faculties.stream()
        .filter(f -> f.getCode().equals(code))
        .findFirst()
        .orElse(null);
    }

    @Override
    public Faculty save(Faculty faculty) {
        faculties.add(faculty);
        return faculty;
    }

    @Override
    public Faculty update(Long code, Faculty faculty) {
        var existing = getByCode(code);
        if (existing == null) {
            //No lo encontro
            return null;
        }
        existing.setName(faculty.getName());
        existing.setAdress(faculty.getAdress());
        return existing;

    }

    @Override
    public void delete(Long code) {
        faculties = faculties.stream()
        .filter(f ->!f.getCode().equals(code))
        .toList();
    }

}
