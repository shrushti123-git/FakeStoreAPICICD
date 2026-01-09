package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payloads.product;

public class ProductsEndPoints {
	
	public static Response CreateProducts(product payload)
	{
		Response response =given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.post_url);
		
		return response;
	}
	
	public static Response GetProducts(int prodId)
	{
		Response response = given()
			.pathParam("id", prodId)
		.when()
			.get(Routes.get_url);
		
		return response;
	}
	
	public static Response updateUser(product payload,int prodId)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("id", prodId)
			.body(payload)
		.when()
			.put(Routes.update_url);
		
		return response;
	}
	
	public static Response deleteUser(int prodId)
	{
		Response response = given()
			.pathParam("id", prodId)
		.when()
			.delete(Routes.delete_url);
		
		return response;
			
	}

}
