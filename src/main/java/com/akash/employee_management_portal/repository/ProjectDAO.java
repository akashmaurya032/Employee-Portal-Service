package com.akash.employee_management_portal.repository;

import java.util.List;

import com.akash.employee_management_portal.model.Project;

public interface ProjectDAO {

	boolean createProject(Project p);

	boolean updateProject(Project p);

	boolean deleteProject(String Project_id);

	Project getProjectDetailsById(String project_id);

	List<Project> getAllProjects();

	boolean assignProjectToClient(String project_id, String client_id);

	List<Project> getProjectDetailsByClientId(String client_id);
}
