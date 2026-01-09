package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.ProductsEndPoints;
import api.payloads.product;
import io.restassured.response.Response;

public class productTest {

	Faker faker;
	product productpayload;
	
	@BeforeClass
	public void setupdata()
	{
		faker = new Faker();
		productpayload = new product();
		
		Faker faker = new Faker();
		product productPayload = new product();

		productPayload.setId(faker.number().numberBetween(1, 10_000));
		productPayload.setTitle(faker.commerce().productName());
		productPayload.setPrice(faker.number().randomDouble(2, 10, 1000));
		productPayload.setDescription(faker.lorem().sentence());
		productPayload.setCategory(faker.commerce().department());
		productPayload.setImage(faker.internet().image());

	}
	
	@Test(priority=1)
	public void testproductuser()
	{
		Response response = ProductsEndPoints.CreateProducts(productpayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 201);
	}
}
