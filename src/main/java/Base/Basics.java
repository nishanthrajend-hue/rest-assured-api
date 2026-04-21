package base;

import Payload.Placee;
import Payload.location;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Basics {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        // Add Place API
        String response = given().log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(location.calllocation())
                .when()
                .post("/maps/api/place/add/json")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .body("scope", equalTo("APP"))
                .extract().response().asString();

        // Extract place_id
        JsonPath js = new JsonPath(response);
        String placeid = js.getString("place_id");
        System.out.println("Place ID: " + placeid);

        // Update Place API ✅ (Correct endpoint + PUT method)
        String updateResponse = given().log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(Placee.updateid(placeid))
                .when()
                .put("/maps/api/place/update/json")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .body("msg", equalTo("Address successfully updated"))
                .extract().response().asString();

        System.out.println(updateResponse);
    }
}