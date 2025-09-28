package Tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class GetAndPost {
	//@Test
	public void getTest() {
		baseURI="https://reqres.in/api";
		given().
			get("/users?page=2").
		then().
			statusCode(200).
			body("data[4].first_name",equalTo("George")).
			body("data.first_name",hasItems("George","Rachal"));
	}
	
	@Test
	public void postTest() {
		Map<String, Object> map = new HashMap<String, Object>();
		
//		map.put("\"name\"", "Pavi");//to get the json format we can import json lib instead of adding escape sequence etc
//		map.put("job", "Engineer");
//		
//		System.out.println(map);
		
		//We have jsonobject lib, so no need to add in map
		
		//JSONObject request = new JSONObject(map);
		JSONObject request = new JSONObject();//removing map inside param
		
		request.put("name", "Pavi");
		request.put("job", "Engineer");
		
		System.out.println(request.toJSONString());
		
		baseURI="https://reqres.in/api";
		
		given().
			header("Content-Type","application/json").
			contentType(ContentType.JSON).
			accept(ContentType.JSON).
			body(request.toJSONString()).
		when().
			post("/users").
		then().
			statusCode(201).log().all();
		
	}
}
