package com.sample.crud.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForUpdateTest {
	@Test
 public void putDataToServer() {
	 JSONObject jsonobj = new JSONObject();
	 jsonobj.put("createdBy", "Ramya");
	 jsonobj.put("status", "Created");
	 jsonobj.put("teamsize", 10);
	 jsonobj.put("projectName", "Ipad");
	 given()
	       .contentType(ContentType.JSON)
	       .when()
	       .put("http://49.249.28.218:8091/project/NH_PROJ_025")
	       .then().assertThat().statusCode(200)
	       .log().all();
 }
}
