package com.devsenior.university.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.university.model.Faculty;
import com.devsenior.university.service.FacultyService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/faculties")
public class FacultyController {//RESTful

    private final FacultyService service;

    public FacultyController(FacultyService service) {
        this.service = service;
    }
    
    @GetMapping
    public List<Faculty> getAllFaculties(){
        return service.getAll();
    }

    @GetMapping("/{code}")
    public Faculty getByCode(@PathVariable Long code){
        return service.getByCode(code);
    }

    @PostMapping
    public Faculty create(@RequestBody Faculty faculty){
        return service.save(faculty);
    }

    @PutMapping("/{code}")
    public Faculty modify(@PathVariable Long code, @RequestBody Faculty faculty){
        return service.update(code,faculty);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable Long code){
        service.delete(code);
    }


}
