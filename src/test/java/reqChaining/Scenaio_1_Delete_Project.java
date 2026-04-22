package reqChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.ProjectPojo;

public class Scenaio_1_Delete_Project {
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
		     String projectID = resp.jsonPath().get("projectId");
		     System.out.println(projectID);
		     
		     //API-2 delete Project
		     given()
		           .delete("http://49.249.28.218:8091/project/"+projectID)
		           .then()
		           .log().all();
	}
}
