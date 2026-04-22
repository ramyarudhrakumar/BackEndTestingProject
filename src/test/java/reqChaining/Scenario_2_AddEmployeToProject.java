package reqChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployeePOJO;
import pojoclass.utility.ProjectPojo;

public class Scenario_2_AddEmployeToProject {
	@Test
	public void postDataToServer() {
		//create an object to pojo class
			Random random = new Random();
			int ranNum=random.nextInt(5000);
			//Api-1 ===> add a poject in side seve
			ProjectPojo pObj = new ProjectPojo("Airtel_"+ranNum,"Created","Deepak",0);
		 Response resp =given()
		      .contentType(ContentType.JSON)
		      .body(pObj)
		      .when()
		      .post("http://49.249.28.218:8091/addProject");
		     resp .then()
		      .assertThat().statusCode(201)
		      .log().all();
		     String projName = resp.jsonPath().get("projectName");
		     System.out.println(projName);
		     //add employee to same project
		     
		  EmployeePOJO empobj =   new EmployeePOJO("Architect", "24/04/1983", "ramya@gmail.com", "user_"+ranNum,18, "9876999832", projName, "ROLE_EMPLOYEE", "user_"+ranNum);
		  given()
	      .contentType(ContentType.JSON)
	      .body(empobj)
	      .when()
	      .post("http://49.249.28.218:8091/employees")
	      .then()
	      .assertThat().statusCode(201)
	      .log().all();
}
}
