package GetAPITestWithBDD;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class GetContactListTest {

    @Test
    public void getContactListTest(){
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
        Response resp =RestAssured.given().log().all()
                .header("authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTk3NGQzNjEwYzYzZjAwMTU0MWY0YmUiLCJpYXQiOjE3NzE4Njg1MTh9.8qtjpgLdXrnOxs3uQl6rxn14aV7dONmiEaUELT7QRB0")
                .when().log().all()
                .get("/contacts")
                .then()
                .extract().response();
//                .assertThat()
//                .statusCode(200);
        System.out.println("Response is : "+resp.getBody().asString());
    }

    @Test
    public void createBook(){
        AuthAPITest authAPITest = new AuthAPITest();
        String token = authAPITest.getAuthTokenUsingFileTest();
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
        Response resp =RestAssured.given().log().all()
                .header("Authorization","Bearer "+token)
                .when().log().all()
                .get("/contacts")
                .then()
                .statusCode(200)
                .extract().response();
        System.out.println("Response is : "+resp.getBody().asString());
    }
}
