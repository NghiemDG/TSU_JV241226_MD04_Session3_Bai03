package webapp.md4_ss03_ex01.controller;

import webapp.md4_ss03_ex01.entity.Project;
import webapp.md4_ss03_ex01.service.IProjectService;
import webapp.md4_ss03_ex01.service.IProjectServiceImp;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "projects", value = "/projects")
public class ProjectServlet extends HttpServlet {
    IProjectService projectService = new IProjectServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null || action.trim().isEmpty()) {
            action = "list";
        }
        switch (action) {
            case "list":
                List<Project> projects = projectService.getProjects();
                req.setAttribute("projects", projects);
                req.getRequestDispatcher("/view/list.jsp").forward(req, resp);
                break;
            case "add":
                RequestDispatcher dispatcher = req.getRequestDispatcher("/view/add.jsp");
                dispatcher.forward(req, resp);
                break;
            case "edit":
                break;
            case "delete":
                int deleteId = Integer.parseInt(req.getParameter("id"));
                projectService.deleteProject(projectService.findById(deleteId));
                resp.sendRedirect("/projects?action=list");
                break;
            default:
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String error = "";
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            error = "Name cannot be empty";
            req.setAttribute("error", error);
            req.getRequestDispatcher("/view/add.jsp").forward(req, resp);
            return;
        }
        String description = req.getParameter("descriptions");
        if (description == null || description.trim().isEmpty()) {
            error = "Descriptions cannot be empty";
            req.setAttribute("error", error);
            req.getRequestDispatcher("/view/add.jsp").forward(req, resp);
            return;
        }
        String image = req.getParameter("image");
        if (image == null || image.trim().isEmpty()) {
            error = "Image cannot be empty";
            req.setAttribute("error", error);
            req.getRequestDispatcher("/view/add.jsp").forward(req, resp);
            return;
        }
        int id = projectService.maxId();
        ;
        Project project = new Project(id + 1, name, description, image);
        projectService.addProject(project);
        resp.sendRedirect(req.getContextPath() + "/projects?action=list");

    }
}
