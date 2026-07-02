package Base;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseApi

{
    public RequestSpecification request;


 @BeforeClass
 public void setUp() {

     RestAssured.baseURI= com.api.utilities.ConfigReader.getProperties("baseUrl");


    }
}
