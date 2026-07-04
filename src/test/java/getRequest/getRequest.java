package getRequest;

import Base.BaseApi;
import EndPoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

public class getRequest extends BaseApi
{

        public static Response getUser() {
           RequestSpecification requestSpecification;
            Response response = BaseApi.getRequestSpecification()

                    .when()

                    .get(Routes.GET_USER);

            System.out.println(response.asPrettyString());
        response.then().log().all();

            Assert.assertEquals(response.statusCode(), 401);
   return response;
        }

    }