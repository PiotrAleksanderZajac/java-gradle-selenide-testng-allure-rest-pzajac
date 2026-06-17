package pl.pzajac.api.tests;

import pl.pzajac.api.steps.UserSteps;
import pl.pzajac.base.BaseApiTest;
import com.google.gson.Gson;
import pl.pzajac.api.model.UserRequest;

import io.qameta.allure.*;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Listeners({AllureTestNg.class})
public class CreateUserApiTest extends BaseApiTest {

    @Test(description = "Creates user and validates API response")
    @Severity(SeverityLevel.CRITICAL)
    @Feature("User API")
    @Story("Create user")
    public void shouldCreateUserWithValidData() {
        Allure.addAttachment("Test Starts", "This should be visible in allure test details");

        UserRequest request = new UserRequest("Piotr", "QA");
        Allure.addAttachment("Payload", "application/json", new Gson().toJson(request));

        given()
                .spec(reqSpec)
                .body(request)
        .when()
                .post(USERS)
        .then()
                .spec(response201Spec) // common assertions
//                .statusCode(201) //assertEquals(201, response.statusCode());
                .body("name", equalTo("Piotr")) //assertEquals("Piotr", response.jsonPath().getString("name"));
                .body("job", equalTo("QA")) //assertEquals("QA", response.jsonPath().getString("job"));
                ;

    }

    //@Step annotation doesn't work with latest java
    @Test(description = "@STEP - seems to not work in Java25")
    @Severity(SeverityLevel.CRITICAL)
    @Feature("User API")
    @Story("Create user")
    public void shouldCreateUserWithValidDataViaSteps() {

        UserSteps steps = new UserSteps();

        UserRequest request = steps.prepareUser("Aleksander", "QA");

        var response = steps.createUser(reqSpec, request);

        steps.validateResponse(response, "Aleksander", "QA");
    }
}
