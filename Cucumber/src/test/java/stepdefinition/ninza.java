package stepdefinition;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
public class ninza {

    Response response;
    static String endpoint;
  
    // Base URI
   
    @Given("Base URI is set for NinzaHRM")
    public void setBaseURI() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    // GET
    @When("I send GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = given()
                .when()
                .get(endpoint);
    }

    // POST
    @When("I send POST request to {string} with project name {string}")
    public void sendPostRequest(String endpoint, String projectName) {

        String body = "{"
                + "\"createdBy\": \"Prithibha\","
                + "\"projectName\": \"" + projectName + "\","
                + "\"status\": \"Completed\","
                + "\"teamSize\": 0"
                + "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(endpoint);
    }

     //PUT
    @When("I send PUT request to {string} with project name {string}")
    public void sendPutRequest(String endpoint, String projectName) {

        String body = "{"
                + "\"createdBy\": \"Nithya\","
                + "\"projectName\": \"" + projectName + "\","
                + "\"status\": \"Completed\","
                + "\"teamSize\": 0"
                + "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(endpoint);
    }

    // DELETE
    @When("I send DELETE request to {string}")
    public void sendDeleteRequest(String endpoint) {

        response = given()
                .when()
                .delete(endpoint);
    }

    // STATUS VALIDATION
    @Then("response status should be {int}")
    public void validateStatus(int statusCode) {
        response.then().statusCode(statusCode);
    }

    // PRINT RESPONSE
    @Then("response should be displayed")
    public void validateResponseDisplayed() {
        response.then().log().all();
    }
}





