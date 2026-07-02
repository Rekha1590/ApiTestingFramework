package getRequest;

import static io.restassured.RestAssured.*;

import Base.BaseApi;
import EndPoints.Routes;
import io.restassured.RestAssured;
import io.restassured.internal.common.assertion.Assertion;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class getRequest extends BaseApi
{
    @Test

        public void getUser() {

            Response response = RestAssured

                    .given()

                    .when()

                    .get(Routes.GET_USER);

            System.out.println(response.asPrettyString());

            Assert.assertEquals(response.statusCode(), 401);

        }

    }