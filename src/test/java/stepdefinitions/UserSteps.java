package stepdefinitions;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;
import io.cucumber.java.en.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import main.java.utils.ConfigReader;
import io.restassured.response.Response;
import static org.junit.Assert.assertEquals;

import java.net.ResponseCache;

public class UserSteps {

    Response response;
    String baseUrl = ConfigReader.getProperty("baseUrl");

    @Given("User sends GET request for product with id {int}")
    public void user_sends_get_request_for_product_with_id(Integer userId) {
        response = given()
                .baseUri(baseUrl)
                .when()
                .get("/products/" + userId);
    }

    @Then("Response status should be {int}")
    public void response_status_should_be(Integer  statusCode) {
        assertEquals((int)statusCode, response.getStatusCode());
    }

    @Then("Response should contain {string}")
    public void response_should_contain(String value) {
        assertTrue(response.getBody().asString().contains(value));
    }
}