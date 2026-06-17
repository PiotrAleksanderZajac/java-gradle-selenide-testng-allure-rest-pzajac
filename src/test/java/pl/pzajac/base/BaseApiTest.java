package pl.pzajac.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;

public class BaseApiTest {

    protected RequestSpecification reqSpec;
    protected ResponseSpecification response201Spec;

    protected static final String USERS = "/users";

    public BaseApiTest() {
        String apiKey = System.getProperty("REQRES_API_KEY");

        reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://reqres.in/api") //3rd party service
                .addHeader("x-api-key", apiKey) //api key required
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .addFilter(new AllureRestAssured())
                .build();

        response201Spec = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .expectBody("id", notNullValue()) //contract based
                .expectBody("createdAt", notNullValue()) //contract based
                .build();
    }

}
