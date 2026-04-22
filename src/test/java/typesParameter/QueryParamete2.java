package typesParameter;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;
public class QueryParamete2 {
	@Test
public void sampleTest() {
	given()
	.queryParam("teamSize",0)
	.when()
	.get("http://49.249.28.218:8091/project")
	.then()
	.log().all();
	
}
}
