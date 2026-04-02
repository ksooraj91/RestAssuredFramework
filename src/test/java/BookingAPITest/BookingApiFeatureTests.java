package BookingAPITest;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class BookingApiFeatureTests {

    @BeforeMethod
    public String getAuth() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        String token = given().log().all()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .when().log().all()
                .post("/auth")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().path("token");
        return token;
    }

    @Test
    public void getBookingIdsTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response res = given().log().all()
                .when()
                .get("/booking")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().response();
        System.out.println("=========================================================");

        JsonPath js = res.jsonPath();
        List<Integer> bookingIds = js.get("bookingid");
        System.out.println("total booking ids: " + bookingIds.size());
        for (int id : bookingIds) {
            System.out.println("booking id: " + id);
        }
    }

    @Test
    public void getBookingIdTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        int newBookingid = createBooking();

        given().log().all()
                .pathParams("bookingid", newBookingid)
                .when()
                .get("/booking/{bookingid}")
                .then().log().all()
                .assertThat().statusCode(200);
    }

    @Test
    public void createBookingTest() {
        Assert.assertNotNull(createBooking());
    }

    @Test
    public void updateBookingTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        int newBookingid = createBooking();
        verifyBookingId(newBookingid);
        String firstName = given().log().all()
                .pathParams("bookingid", newBookingid)
                .contentType("application/json")
                .header("Cookie", "token=" + getAuth())
                .body("{\n" +
                        "    \"firstname\" : \"James\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .when().log().all()
                .put("/booking/{bookingid}")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().path("firstname");

        System.out.println("First Name is : " + firstName);
    }

    @Test
    public void partialBookingTest() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        int newBookingid = createBooking();
        verifyBookingId(newBookingid);
        given().log().all()
                .pathParams("batchId", newBookingid)
                .contentType("application/json")
                .header("Cookie", "token=" + getAuth())
                .body("{\n" +
                        "    \"firstname\" : \"Sooraj\",\n" +
                        "    \"lastname\" : \"K\"\n" +
                        "}")
                .when().log().all()
                .patch("/booking/{batchId}")
                .then().log().all()
                .assertThat().statusCode(200)
                .and()
                .body("firstname", equalTo("Sooraj"))
                .and()
                .body("lastname", equalTo("K"));
    }

    @Test
    public void deleteBookingTest(){
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        int newBookingid = createBooking();
        verifyBookingId(newBookingid);
        given().log().all()
                .pathParams("batchId", newBookingid)
                .contentType("application/json")
                .header("Cookie", "token=" + getAuth())
                .when().delete("/booking/{batchId}")
                .then().log().all()
                .assertThat().statusCode(201);
    }

    public void verifyBookingId(int newBookingid) {
        given().log().all()
                .pathParams("batchId", newBookingid)
                .when().get("/booking/{batchId}")
                .then().log().all()
                .assertThat().statusCode(200);
    }

    public int createBooking() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        int newBookingId = given().log().all()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .when().log().all()
                .post("/booking")
                .then().log().all()
                .assertThat().statusCode(200).statusLine("HTTP/1.1 200 OK")
                .extract().path("bookingid");
        return newBookingId;
    }
}
