package typesParameter;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;
public class PathParamete {
	@Test
public void sampleTest() {
	given()
	.pathParam("projectId", "NH_PROJ_1832")
	.when()
	.get("http://49.249.28.218:8091/project/{projectId}")
	.then()
	.log().all();
	
}
}
