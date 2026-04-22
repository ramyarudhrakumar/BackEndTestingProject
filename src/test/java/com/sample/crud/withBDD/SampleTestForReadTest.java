package com.sample.crud.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;


public class SampleTestForReadTest {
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
