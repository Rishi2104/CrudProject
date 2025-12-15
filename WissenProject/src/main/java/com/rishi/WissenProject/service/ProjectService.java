package com.rishi.WissenProject.service;

import com.rishi.WissenProject.entity.ProjectEntity;
import com.rishi.WissenProject.repo.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProjectService {
    private ProjectRepository pr;

    public ProjectService(ProjectRepository projectRepository){
        this.pr = projectRepository;
    }

    public List<ProjectEntity> getAll(){
        return pr.findAll();
    }
    public ProjectEntity inertProject(ProjectEntity project){
        return pr.save(project);
    }
}
