package com.sample.crud.withBDD;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class SampleTestForDeleteServe {
	@Test
	public void deleteDataFromServer() {
given()
      .delete("http://49.249.28.218:8091/project/NH_PROJ_025")
      .then().assertThat().statusCode(204)
      .log().all();
}
}
