package webapp.md4_ss03_ex01.service;

import webapp.md4_ss03_ex01.entity.Project;

import java.util.ArrayList;
import java.util.List;

public class IProjectServiceImp implements IProjectService {
    private static List<Project> projects;

    static {
        projects = new ArrayList<Project>();
        projects.add(new Project(1, "Xây cầu Nhật Tân", "Hoành tráng", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQTAxMHgh68nLOIxgZBZ4AyWGtkxgs4Za2w0g&s"));
        projects.add(new Project(2, "Tàu đường sắt Bắc Nam", "Đẹp nhất thế giới", "https://images2.thanhnien.vn/528068263637045248/2024/2/20/p1-duong-sat-tai-viet-nam-shutterstock1236609283-online-17084483655481581799561.jpg"));
        projects.add(new Project(3, "Vinhome OceanPark", "Thành phố Biển", "https://gcp-cdn.vinhomes.vn/cms-data/styles/images_803x556/public/2021_10/%E1%BA%A2nh%20t%C3%B4ng%20th%E1%BB%83%20khu%20%C4%91%C3%B4%20th%E1%BB%8B_1634554022.jpg?itok=K3vKdGuO"));
    }

    @Override
    public List<Project> getProjects() {
        System.out.println("Số lượng dự án: " + projects.size());
        return projects;
    }

    @Override
    public void addProject(Project project) {
        projects.add(project);
    }

    @Override
    public int maxId() {
        int max = 0;
        for (Project project : projects) {
            if (project.getId() > max) {
                max = project.getId();
            }
        }
        return max;
    }

    ;

    @Override
    public void deleteProject(Project project) {
        projects.remove(project);
    }

    @Override
    public Project findById(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }
}
