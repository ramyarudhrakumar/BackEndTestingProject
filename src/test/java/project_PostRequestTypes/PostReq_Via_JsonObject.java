package project_PostRequestTypes;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PostReq_Via_JsonObject {
	@Test
	 public void postDataToServer() {
		 JSONObject jsonobj = new JSONObject();
		 jsonobj.put("createdBy", "Ramya");
		 jsonobj.put("status", "Created");
		 jsonobj.put("teamsize", 10);
		 jsonobj.put("projectName", "App_1");
		given()
		      .contentType(ContentType.JSON)
		      .body(jsonobj.toJSONString())
		      .when()
		      .post("http://49.249.28.218:8091/addProject")
		      .then()
		      .assertThat().statusCode(201)
		      .log().all();
	 }

}
