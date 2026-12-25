package com.syedirfan.base;
import com.syedirfan.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
public class BaseApiTest {
 protected RequestSpecification spec;
 @BeforeClass public void setUp(){
  spec=new RequestSpecBuilder()
   .setBaseUri(ConfigReader.get("base.url"))
   .setContentType(ContentType.JSON)
   .log(LogDetail.URI).build();
  RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
 }
}
