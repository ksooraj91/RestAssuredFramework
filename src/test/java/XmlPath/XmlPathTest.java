package XmlPath;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class XmlPathTest {

    @Test
    public void testXmlPathTest() {
        RestAssured.baseURI = "https://gorest.co.in";

        Response response = given().log().all()
                .when()
                .get("/public/v2/users.xml")
                .then()
                .extract().response();

        String responseBody = response.asString();
//        System.out.println("Response Body: " + responseBody);
        XmlPath xmlPath = new XmlPath(responseBody);

        String emails =xmlPath.getString("**.findAll { it.name == 'Deeptanshu Jain' }.email");
//        List<String> emails = xmlPath.getList("objects.object.findAll { it.name == 'Deeptanshu Jain' }.email");
        System.out.println("email id is : "+emails);
        System.out.println("+++++++++++++++++++");
        List<String> emailList = xmlPath.getList("objects.object.email");
        for (String email : emailList) {
            System.out.println(email);
        }

    }
}
