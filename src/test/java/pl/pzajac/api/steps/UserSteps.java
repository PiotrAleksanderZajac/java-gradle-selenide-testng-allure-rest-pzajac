package pl.pzajac.api.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pl.pzajac.api.model.UserRequest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserSteps {

    @Step("Prepare user payload: name={name}, job={job}")
    public UserRequest prepareUser(String name, String job) {
        return new UserRequest(name, job);
    }

    @Step("Send POST /users request")
    public Response createUser(RequestSpecification spec, UserRequest request) {
        return given()
                .spec(spec)
                .body(request)
                .when()
                .post("/users");
    }

    @Step("Validate response fields: expectedName={expectedName}, expectedJob={expectedJob}")
    public void validateResponse(Response response, String expectedName, String expectedJob) {
        response.then()
                .body("name", equalTo(expectedName))
                .body("job", equalTo(expectedJob));
    }
}
