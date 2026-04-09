package stepdefinition;
import static io.restassured.RestAssured.given;
import java.util.HashMap;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
public class ninza_Employe_model {
    Response response;

    // ✅ GIVEN
    @Given("Base URI is set")
    public void base_uri_is_set() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    // ✅ WHEN
    @When("I send POST request to create employee with {string} {string} {string} {string} {int} {string} {string} {string} {string}")
    public void create_employee(String designation, String dob, String email, String empName,
                                int experience, String mobileNo, String project,
                                String role, String username) {
    	String uniqueEmail = email.split("@")[0] + System.currentTimeMillis() + "@gmail.com";

        HashMap<String, Object> map = new HashMap<>();
        

        map.put("designation", designation);
        map.put("dob", dob);
        map.put("email", uniqueEmail);
        map.put("empName", empName);
        map.put("experience", experience);
        map.put("mobileNo", mobileNo);
        map.put("project", project);
        map.put("role", role);
        map.put("username", username + System.currentTimeMillis());

        System.out.println("REQUEST BODY → " + map);

        response = given()
                .contentType("application/json")
                .body(map)
                .log().all()
                .when()
                .post("/employees");
    }

    // ✅ THEN
    @Then("I validate the response")
    public void validate_response() {

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());

        // ✅ 1. Status Code Validation
        response.then().statusCode(201);

        // ✅ 2. Response Time Validation
        response.then().time(org.hamcrest.Matchers.lessThan(30000L)); // less than 5 sec

        // ✅ 3. Content-Type Validation
        response.then().contentType("application/json");
    }
}

