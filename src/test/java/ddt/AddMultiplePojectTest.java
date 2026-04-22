package ddt;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class AddMultiplePojectTest {
 @Test(dataProvider = "getData")
	public void sampleTest(String pName, String status) {
		
		String reqBody = "{\r\n"
				+ "\"createdBy\":\"Ramya\",\r\n"
				+ "\"projectName\":\""+pName+"\",\r\n"
				+ "\"status\":\""+status+"\",\r\n"
				+ "\"teamSize\":0\r\n"
				+ "}";
	 given()
	       .contentType(ContentType.JSON)
	       .body(reqBody)
	      .when()
	             .post("http://49.249.28.218:8091/addProject")
	             .then()
	             .log().all();
	       
	}
	@DataProvider
	public Object  getData() throws Throwable {
		ExcelUtility elib = new ExcelUtility();
		int count =elib.getRowCount("testdata");
		Object [][] objarr = new Object[count][2]; 
		for(int i =0; i <count;i++)
		{
			objarr[i][0] = elib.getDataFromExcel("testdata", i+1, 0);
			objarr[i][1] = elib.getDataFromExcel("testdata", i+1, 1);
		}
		
		 return objarr;
		
	}
}
