package stepdefinitions;
import static io.restassured.RestAssured.*;


import hooks.Hooks;
import io.cucumber.java.en.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utils.ConfigReader;
import io.restassured.response.Response;
import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertEquals;

public class UserSteps {

    Response response;
    String baseUrl = ConfigReader.getProperty("baseUrl");

    @Given("User sends GET request for product with id {int}")
    public void user_sends_get_request_for_product_with_id(Integer userId) {
        Hooks.stepNode.info("User sends GET request for product with id "+userId );

        response = given()
                .baseUri(baseUrl)
                .when()
                .get("/products/" + userId);

        Hooks.stepNode.info("<pre>" + response.prettyPrint() + "</pre>");
    }

    @Then("Response status should be {int}")
    public void response_status_should_be(Integer  statusCode) {
        assertEquals((int)statusCode, response.getStatusCode());
        Hooks.stepNode.info("Response status should be"+ statusCode);
    }

    @Then("Response should contain {string}")
    public void response_should_contain(String value) {
        assertTrue(response.getBody().asString().contains(value));
    }
}