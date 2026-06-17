package pl.pzajac.api.steps;

import io.qameta.allure.Allure;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import pl.pzajac.api.model.UserRequest;
import pl.pzajac.base.BaseApiTest;

import static io.restassured.RestAssured.given;

public class UserApiSteps extends BaseApiTest {

    private final ObjectMapper mapper = new ObjectMapper();

    public Response createUser(String name, String job) {

        return Allure.step("Create user: " + name + " with job: " + job, () -> {

            UserRequest request = new UserRequest(name, job);

            String json = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(request);
            Allure.addAttachment("Request body", "application/json", json);

            Response response = given()
                    .spec(reqSpec)
                    .body(request)
                    .post("/users");

            Allure.addAttachment("Response body", "application/json", response.getBody().asString());

            return response;
        });
    }

    public void validateUser(Response response) {

        Allure.step("Validate user response", () -> {

            Allure.step("Check status code", () -> {
                response.then().spec(response201Spec);
            });

            Allure.step("Check name field", () -> {
                assert response.jsonPath().getString("name") != null;
            });

            Allure.step("Check job field", () -> {
                assert response.jsonPath().getString("job") != null;
            });
        });
    }

    public void validateUser(Response response, String expectedName, String expectedJob) {

        Allure.step("Validate user response", () -> {

            Allure.step("Check status code", () -> {
                response.then().spec(response201Spec);
            });

            Allure.step("Check name field equals expected", () -> {
                String actualName = response.jsonPath().getString("name");
                assert actualName.equals(expectedName) :
                        "Expected name: " + expectedName + " but actual is: " + actualName;
            });

            Allure.step("Check job field equals expected", () -> {
                String actualJob = response.jsonPath().getString("job");
                assert actualJob.equals(expectedJob) :
                        "Expected job: " + expectedJob + " but actual is: " + actualJob;
            });
        });
    }

}
