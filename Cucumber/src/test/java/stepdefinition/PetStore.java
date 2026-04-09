//package stepdefinition;
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import static io.restassured.RestAssured.given;
//
//public class PetStore {
//	
//
//	    Response response;
//	    @Given("Base URI is set for Petstore")
//	    public void setBaseURI() {
//	        RestAssured.baseURI = "https://petstore.swagger.io/v2";
//	    }
//	    @When("I send request with pet id {int} and name {string}")
//	    public void createPet(int petId, String petName) {
//
//	        String body = "{"
//	                + "\"id\": " +petId + ","
//	                + "\"category\": {\"id\": 0,\"name\": \"string\"},"
//	                + "\"name\": \"" + petName + "\","
//	                + "\"photoUrls\": [\"string\"],"
//	                + "\"tags\": [{\"id\": 0,\"name\": \"string\"}],"
//	                + "\"status\": \"available\""
//	                + "}";
//
//	        response = given()
//	                .contentType(ContentType.JSON)
//	                .body(body)
//	                .when()
//	                .post("/pet");
//	    }
//
//	    
//	    // ========================
//	    // GET PET
//	    // ========================
//	    @When("I send GET request for pet id {int}")
//	    public void sendGetRequest(int id) {
//
//	        response = RestAssured
//	                .given()
//	                .when()
//	                .get("/pet/" + id);
//	    }
//
//	    // ========================
//	    // UPDATE PET (PUT)
//	    // ========================
//	    @When("I send PUT request with pet id {int} and name {string}")
//	    public void sendPutRequest(int id, String name) {
//
//	        String body = "{"
//	                + "\"id\": " + id + ","
//	                + "\"category\": {\"id\": 0,\"name\": \"string\"},"
//	                + "\"name\": \"" + name + "\","
//	                + "\"photoUrls\": [\"string\"],"
//	                + "\"tags\": [{\"id\": 0,\"name\": \"string\"}],"
//	                + "\"status\": \"available\""
//	                + "}";
//
//	        response = RestAssured
//	                .given()
//	                .contentType(ContentType.JSON)
//	                .body(body)
//	                .when()
//	                .put("/pet");
//	    }
//
//	    // ========================
//	    // DELETE PET
//	    // ========================
//	    @When("I send DELETE request for pet id {int}")
//	    public void sendDeleteRequest(int id) {
//
//	        response = RestAssured
//	                .given()
//	                .when()
//	                .delete("/pet/" + id);
//	    }
//
//	    // ========================
//	    // STATUS VALIDATION
//	    // ========================
////	    @Then("response status should be {int}")
////	    public void validateStatus(int statusCode) {
////	        response.then().statusCode(statusCode);
////	    }
////
////	    // ========================
////	    // DISPLAY RESPONSE
////	    // ========================
////	    @Then("response should be displayed")
////	    public void displayResponse() {
////	        response.then().log().all();
////	    }
//	
//	    
//	}
//
//
//
//
//
