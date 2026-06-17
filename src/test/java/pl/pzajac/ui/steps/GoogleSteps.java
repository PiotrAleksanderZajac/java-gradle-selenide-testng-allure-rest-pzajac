package pl.pzajac.ui.steps;

import com.codeborne.selenide.Condition;
import io.qameta.allure.Allure;
import pl.pzajac.ui.pages.GoogleSearchPage;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class GoogleSteps {

    private final GoogleSearchPage google = new GoogleSearchPage();

    public void openGoogle() {
        Allure.step("Open Google homepage", () -> {
            google.openPage();
        });
    }

    public void searchFor(String query) {
        Allure.step("Search for: " + query, () -> {
            google.searchFor(query);
        });
    }

    public void verifyResultsContain(String expected) {
        Allure.step("Verify results contain: " + expected, () -> {
            google.results().shouldHave(Condition.text(expected));
        });
    }

    public void acceptCookiesIfVisible() {
        Allure.step("Accept Google cookies popup if visible", () -> {

            // Najpewniejszy selektor — po TEKŚCIE
            if ($$("div").findBy(Condition.text("Odrzuć wszystko")).exists()) {
                $$("div").findBy(Condition.text("Odrzuć wszystko")).click();
                return;
            }

            // Fallback po angielsku
            if ($$("div").findBy(Condition.text("Reject all")).exists()) {
                $$("div").findBy(Condition.text("Reject all")).click();
            }
        });
    }
}
