package pl.pzajac.api.tests;

import io.qameta.allure.Allure;
import org.testng.annotations.Test;

public class SimpleAllureTestWithSteps {

    @Test
    public void shouldShowSimpleSteps() {

        Allure.step("Step 1: Hello", () -> {
            System.out.println("Hello");
        });

        Allure.step("Step 2 with nested steps: GoodBye", () -> {

            Allure.step("First child", () -> {
                System.out.println("print first child");
            });

            Allure.step("Second child", () -> {
                System.out.println("print second child");
            });

            Allure.step("Abandoned child");

            System.out.println("Goodbye");
        });


        Allure.step("Step 3: Dummy validation", () -> {
            int x = 5;
            if (x != 5) {
                throw new AssertionError("Validation failed");
            }
        });
    }
}
