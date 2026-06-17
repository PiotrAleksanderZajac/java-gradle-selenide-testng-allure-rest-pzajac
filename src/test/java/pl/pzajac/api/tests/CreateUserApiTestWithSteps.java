package pl.pzajac.api.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import pl.pzajac.api.steps.UserApiSteps;

public class CreateUserApiTestWithSteps {

    private final UserApiSteps steps = new UserApiSteps();

    @Test(description = "Creates user and soft validates API response")
    public void shouldCreateUserWithSoftValidation() {

        Response response = steps.createUser("Piotr", "QA");

        steps.validateUser(response);
    }

    @Test(description = "Creates user and hard validates API response")
    public void shouldCreateUserWithHardValidation() {

        Response response = steps.createUser("Piotr", "QA");

        steps.validateUser(response, "Piotr", "QA");
    }
}
