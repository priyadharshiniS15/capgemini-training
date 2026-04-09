//package stepdefinition;
//import static io.restassured.RestAssured.*;
//import static org.hamcrest.Matchers.*;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//public class RestFakeApi {
//    Response response;
//
//    // ================= BACKGROUND =================
//
//    @Given("Base URI is set for FakeRestAPI")
//    public void base_uri_is_set_for_fake_rest_api() {
//
//        RestAssured.baseURI = "https://fakerestapi.azurewebsites.net/api/v1";
//    }
//
//    // ================= GET =================
//
//    @When("I send GET request to {string}")
//    public void i_send_get_request_to(String endpoint) {
//
//        response = given()
//                    .when()
//                    .get(endpoint);
//
//        response.then().log().all();
//    }
//
//    // ================= POST =================
//
//    @When("I send POST request to {string} with activity title {string}")
//    public void i_send_post_request_to_with_activity_title(String endpoint, String title) {
//
//        String requestBody = "{\n" +
//                "  \"id\": 117,\n" +
//                "  \"title\": \"" + title + "\",\n" +
//                "  \"dueDate\": \"2026-03-12T02:53:11.472Z\",\n" +
//                "  \"completed\": true\n" +
//                "}";
//
//        response = given()
//                    .contentType(ContentType.JSON)
//                    .body(requestBody)
//                    .when()
//                    .post(endpoint);
//
//        response.then().log().all();
//    }
//
//    // ================= PUT =================
//
//    @When("I send PUT request to {string} with activity title {string}")
//    public void i_send_put_request_to_with_activity_title(String endpoint, String title) {
//
//        String requestBody = "{\n" +
//                "  \"id\": 3,\n" +
//                "  \"title\": \"" + title + "\",\n" +
//                "  \"dueDate\": \"2026-03-12T03:01:11.384Z\",\n" +
//                "  \"completed\": true\n" +
//                "}";
//
//        response = given()
//                    .contentType(ContentType.JSON)
//                    .body(requestBody)
//                    .when()
//                    .put(endpoint);
//
//        response.then().log().all();
//    }
//
//    // ================= DELETE =================
//
//    @When("I send DELETE request to {string}")
//    public void i_send_delete_request_to(String endpoint) {
//
//        response = given()
//                    .when()
//                    .delete(endpoint);
//
//        response.then().log().all();
//    }
//
//    // ================= COMMON VALIDATION =================
//
//    @Then("response status should be {int}")
//    public void validateStatus(int statusCode) {
//        response.then().statusCode(statusCode);
//   }
//
//    @Then("response should be displayed")
//    public void response_should_be_displayed() {
//
//        response.then().log().all();
//    }
//}
//


