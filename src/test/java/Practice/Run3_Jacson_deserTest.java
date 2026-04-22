package Practice;

import java.io.File;

import tools.jackson.databind.ObjectMapper;

public class Run3_Jacson_deserTest {
public static void main(String[] args) {
	ObjectMapper objM = new ObjectMapper();
	 Project pObj =objM.readValue(new File("./project.json"), Project.class);
	System.out.println(pObj.getProjectName());
	System.out.println(pObj.getTeamSize());
	System.out.println(pObj.getStatus());
	System.out.println(pObj.getCreateBy());
}
}
