package Base;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import io.restassured.RestAssured;
public class BaseApi

{
    public RequestSpecification request;

    public void BaseAPI() {

        request = RestAssured.given()

                .baseUri("https://reqres.in")

                .contentType(ContentType.JSON);

    }
}
