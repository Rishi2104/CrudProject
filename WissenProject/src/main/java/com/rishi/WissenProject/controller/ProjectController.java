package com.rishi.WissenProject.controller;

import com.rishi.WissenProject.entity.ProjectEntity;
import com.rishi.WissenProject.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {
    private ProjectService ps;
    public ProjectController(ProjectService service){
        this.ps = service;
    }

    @GetMapping("/info")
    public List<ProjectEntity> getInfo(){
        return ps.getAll();
    }

    @PostMapping("/insert")
    public ProjectEntity createProject(@RequestBody ProjectEntity project){
        return ps.inertProject(project);
    }

}

