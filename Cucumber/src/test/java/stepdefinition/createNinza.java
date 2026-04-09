//package stepdefinition;
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//
//import static io.restassured.RestAssured.*;
//
//import java.util.HashMap;
//public class createNinza {
//	Response response;
//
//    @Given("Base URI is set")
//    public void base_uri_is_set() {
//        RestAssured.baseURI = "http://49.249.28.218:8091";
//    }
//
//    @When("I send POST request with {string} {string} {string} {int}")
//    public void i_send_post_request(String createdBy, String projectName, String status, int teamSize) {
//
//        HashMap<String, Object> map = new HashMap<>();
//        map.put("createdBy", createdBy);
//        map.put("projectName", projectName + "_" + System.currentTimeMillis());
//        map.put("status", status);
//        map.put("teamSize", teamSize);
//        map.put("createdOn", "2026-03-24"); // ✅ ADD THIS
//
//        response = given()
//                .contentType("application/json")
//                .body(map)
//                .when()
//                .post("/addProject");
//    }
//
//    @Then("I validate the response")
//    public void i_validate_the_response() {
//        System.out.println("Status Code: " + response.getStatusCode());
//        System.out.println("Response Body: " + response.asPrettyString());
//
//        response.then().statusCode(201);
//    }
//}


