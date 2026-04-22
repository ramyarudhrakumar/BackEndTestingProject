package project_PostRequestTypes;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.utility.*;

public class PostReq_via_pojoClass {
	@Test



public void postDataToServer() {
	//create an object to pojo class
		Random random = new Random();
		int ranNum=random.nextInt(5000);
		//ProjectPojo pObj = new ProjectPojo("Airtel_"+ranNum,"Created","Deepak",10);
	given()
	     // .contentType(ContentType.JSON)
	     // .body(pObj)
	      //.when()
	      .get("http://49.249.28.218:8091/projects")
	      .then()
	      .assertThat().statusCode(200)
	      .log().all();
}
}
