package pl.pzajac.ui.tests;

import org.testng.annotations.Test;
import pl.pzajac.base.BaseTest;
import pl.pzajac.ui.steps.GoogleSteps;

public class GoogleSearchTest extends BaseTest {

    private final GoogleSteps steps = new GoogleSteps();

    @Test(description = "UI - Google search test using Selenide + Steps + Allure")
    public void googleSearchTest() {

        steps.openGoogle();
        steps.acceptCookiesIfVisible();
        steps.searchFor("Selenide");
        steps.verifyResultsContain("selenide.org");
    }
}
