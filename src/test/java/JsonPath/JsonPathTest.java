package JsonPath;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

public class JsonPathTest {

    @Test
    public void getProductAPITest_JsonPath(){
        RestAssured.baseURI = "https://fakestoreapi.com";

        Response outResponse =given().when().get("/products");

        String jsResponse = outResponse.asString();
        ReadContext contex =JsonPath.parse(jsResponse);
        List<Number>list =contex.read("$[?(@.price>700)]");
//        String resp =contex.read("$[?(@.price>50)]");
        System.out.println(list);
    }
}
