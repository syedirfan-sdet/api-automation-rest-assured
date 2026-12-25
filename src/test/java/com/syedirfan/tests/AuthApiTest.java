package com.syedirfan.tests;
import com.syedirfan.base.BaseApiTest;
import com.syedirfan.utils.ConfigReader;
import org.testng.annotations.Test;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class AuthApiTest extends BaseApiTest {
 @Test(groups="smoke") public void validLoginReturnsToken(){
  given().spec(spec).body(Map.of("username",ConfigReader.get("username"),
    "password",ConfigReader.get("password")))
   .when().post("/auth/login")
   .then().statusCode(200)
   .body("accessToken",not(emptyString()))
   .body("username",equalTo(ConfigReader.get("username")));
 }
 @Test public void invalidLoginIsRejected(){
  given().spec(spec).body(Map.of("username",ConfigReader.get("username"),
    "password","wrong-password"))
   .when().post("/auth/login")
   .then().statusCode(400);
 }
}
