package Tests;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PutPatchAndDelete {
	@Test
	public void putTest() {

		JSONObject request = new JSONObject();
		request.put("name", "Pavi");
		request.put("job", "Engineer");
		
		System.out.println(request.toJSONString());
		
		baseURI="https://reqres.in/api";
		
		given().
			header("Content-Type","application/json").
			header("x-api-key:","reqres-free-v1").
			contentType(ContentType.JSON).
			accept(ContentType.JSON).
			body(request.toJSONString()).
		when().
			put("/users/2").
		then().
			statusCode(200).log().all();
		
	}
	
	@Test
	public void patchTest() {

		JSONObject request = new JSONObject();
		request.put("name", "Pavi");
		request.put("job", "Engineer");
		
		System.out.println(request.toJSONString());
		
		baseURI="https://reqres.in";
		
		given().
			header("Content-Type","application/json").
			header("x-api-key:","reqres-free-v1").
			contentType(ContentType.JSON).
			accept(ContentType.JSON).
			body(request.toJSONString()).
		when().
			patch("/api/users/2").
		then().
			statusCode(200).log().all();
		
	}
	
	@Test
	public void deleteTest() {

		
		baseURI="https://reqres.in";
		
		when().
			delete("/api/users/2").
		then().
			statusCode(204).log().all();
		
	}
}
