package project_PostRequestTypes;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PostReq_via_HashmapTest {
	@Test
public void postDataToServer() {
	HashMap<String,Object> map = new HashMap();
	 map.put("createdBy", "Ramya");
	map.put("status", "Created");
	 map.put("teamsize", 10);
	 map.put("projectName", "App_1");
	given()
	      .contentType(ContentType.JSON)
	      .body(map)
	      .when()
	      .post("http://49.249.28.218:8091/addProject")
	      .then()
	      .assertThat().statusCode(201)
	      .log().all();
}
}
