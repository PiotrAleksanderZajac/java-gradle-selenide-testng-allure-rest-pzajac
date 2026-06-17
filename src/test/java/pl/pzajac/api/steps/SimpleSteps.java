package pl.pzajac.api.steps;

import io.qameta.allure.Step;

public class SimpleSteps {

    @Step("Step 1: Say hello")
    public void sayHello() {
        System.out.println("Hello");
    }

    @Step("Step 2: Say goodbye")
    public void sayGoodbye() {
        System.out.println("Goodbye");
    }
}