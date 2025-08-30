package com.factory.service;

import com.factory.dao.ProjectDAO;
import com.factory.model.Project;

import java.util.List;

public class ProjectService {
    private final ProjectDAO projectDAO = new ProjectDAO();

    public List<Project> listAllProjects() {
        return projectDAO.getAllProjects();
    }
}
