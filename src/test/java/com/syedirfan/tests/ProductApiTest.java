package com.syedirfan.tests;
import com.syedirfan.base.BaseApiTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class ProductApiTest extends BaseApiTest {
 @Test(groups="smoke") public void getProductsReturnsList(){
  given().spec(spec).when().get("/products")
   .then().statusCode(200).contentType(containsString("application/json"))
   .body("products.size()",greaterThan(0))
   .body("products[0].id",notNullValue())
   .body("products[0].title",not(emptyString()))
   .time(lessThan(5000L));
 }
 @Test public void getProductById(){
  given().spec(spec).pathParam("id",1).when().get("/products/{id}")
   .then().statusCode(200).body("id",equalTo(1))
   .body("title",not(emptyString())).body("price",greaterThan(0f));
 }
 @Test public void searchProducts(){
  given().spec(spec).queryParam("q","phone").when().get("/products/search")
   .then().statusCode(200).body("products.size()",greaterThan(0));
 }
 @Test public void unknownProductReturns404(){
  given().spec(spec).when().get("/products/99999").then().statusCode(404);
 }
}
