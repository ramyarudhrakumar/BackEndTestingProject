package Practice;

import java.io.File;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import tools.jackson.databind.ObjectMapper;
@JsonPropertyOrder(
	value = {
			"createBy",
			"projectName",
			"teamSize",
			"status"
	}
	
)
@JsonIgnoreProperties(
		value = {"teamSize"
				
		},allowSetters = true)
class Project{   //POJO Class Plain Old Java Object
	private String projectName;
	@JsonProperty(value = "create By")
	private String createBy;
	private int teamSize;
	private String status;
	private Project() {}
	public Project(String projectName, String createBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createBy = createBy;
		this.teamSize = teamSize;
		this.status = status;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
public class Run1JacsonSerTest {
public static void main(String[] args) throws Throwable {
	Project pobj = new Project("Orange","Ramya",10,"created");
	ObjectMapper objM = new ObjectMapper();
	objM.writeValue(new File("./project.json"),pobj);
	System.out.println("======End======");
}
}
