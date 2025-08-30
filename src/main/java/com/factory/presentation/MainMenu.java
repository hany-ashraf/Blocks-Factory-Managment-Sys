package com.factory.presentation;

import com.factory.model.Project;
import com.factory.service.ProjectService;

import java.util.List;

public class MainMenu {
    public static void main(String[] args) {
        ProjectService projectService = new ProjectService();
        List<Project> projects = projectService.listAllProjects();

        System.out.println("==== Factory Projects ====");
        for (Project p : projects) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getTotalBlocks());
        }
    }
}
