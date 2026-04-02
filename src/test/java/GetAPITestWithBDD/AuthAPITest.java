package GetAPITestWithBDD;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

public class AuthAPITest {

    @Test
    public void getAuthTokenTest(){
        RestAssured.baseURI="https://restful-booker.herokuapp.com/";
     Response response =   given().log().all()
                .contentType(ContentType.JSON)
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .when().log().all()
                .post("/json")
                .then().log().all()
                .assertThat().statusCode(200).extract().response();
    }


    public String getAuthTokenUsingFileTest() {
    RestAssured.baseURI="https://restful-booker.herokuapp.com/";
    Response response =given().log().all()
            .contentType(ContentType.JSON)
            .body(new File("./src/test/resources/json/auth.json"))
            .when().log().all()
            .post("/auth")
            .then().log().all()
            .assertThat().statusCode(200).extract().response();

    JsonPath jsonPath = response.jsonPath();
    String token = jsonPath.getString("token");
    System.out.println("token is : "+token);
    return token;
    }
}
