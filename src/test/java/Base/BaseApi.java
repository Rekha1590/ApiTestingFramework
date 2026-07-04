package Base;
//import com.api.utilities.ConfigReader;

import io.restassured.specification.RequestSpecification;

import io.restassured.RestAssured;

public class BaseApi

{
    public static RequestSpecification getRequestSpecification() {

        RestAssured.baseURI = com.api.utilities.ConfigReader.getProperty("baseUrl");

        return RestAssured

                .given()

                .header("Content-Type", "application/json");

    }

}

