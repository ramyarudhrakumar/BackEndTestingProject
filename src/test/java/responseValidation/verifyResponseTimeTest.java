package responseValidation;

import static io.restassured.RestAssured.given;

import java.util.concurrent.TimeUnit;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class verifyResponseTimeTest {
	@Test
public void verifyResponseTime() {
	Response resp =given()
	      .get("http://49.249.28.218:8091/projects");
	      resp.then().log().all(); 
	      long timetaken=resp.time();
	      long timetakenSec = resp.timeIn(TimeUnit.SECONDS);
	      System.out.println(timetaken);
	      System.out.println(timetakenSec);
	      resp.then().assertThat().time(Matchers.lessThan(900L));
	      resp.then().assertThat().time(Matchers.greaterThan(300L));
	      resp.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));
}
}
