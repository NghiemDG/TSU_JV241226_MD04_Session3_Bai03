package webapp.md4_ss03_ex01.service;

import webapp.md4_ss03_ex01.entity.Project;

import java.util.List;

public interface IProjectService {
    List<Project> getProjects();

    void addProject(Project project);

    int maxId();

    void deleteProject(Project project);
    Project findById(int id);
}
