package POSTAPIWithCreateUser;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

public class CreateUserAPITest {

    @Test
    public void getContactListTest(){
        RestAssured.baseURI = "https://gorest.co.in/";

        int id = given().log().all()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer 615daecf5e45bc410e7e4c7928916a86345a8992f903b60ce20c6041137e10e2")
                .body(new File("./src/test/resources/json/CreateUser.json"))
                .when().log().all()
                .post("/public/v2/users")
                .then().log().all()
                .assertThat().statusCode(201)
                .extract()
                .path("id");

        System.out.println("Id value is "+id);
    }


}
