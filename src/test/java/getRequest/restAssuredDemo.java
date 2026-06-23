package getRequest;

import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.*;

public class restAssuredDemo {

    Response resp = given()
            .auth()
            .oauth("", "", "", "")
            .post("https://localhost:8080");

    // System.out.println(res);

<table>
<tr><td>John</td></tr>
<tr><td>Peter</td></tr>
<tr><td>John</td></tr>
</table>

   Set<String> set = new HashSet<>();

   List<WebElement> rows = driver.findElements(By.xpath("//tr"));

    for(String  row:rows)
    {
        String name = driver.findElements(By.xpath("//tr[i]")).getText();
        if(!name.add())
        {
            System.out.println("");
        }
    }}