package getRequest;

import static io.restassured.RestAssured.*;
import io.restassured.internal.common.assertion.Assertion;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class getRequest {

@Test
public void testStatusCode()
{
    Response response=get("https://fake-json-api.mock.beeceptor.com/users\n" + "\n");
 int status=response.getStatusCode();
    System.out.println(status);
    Assert.assertEquals(status,200);
}

}
