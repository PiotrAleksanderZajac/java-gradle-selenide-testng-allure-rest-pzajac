package pl.pzajac.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class GoogleSearchPage {

    private final SelenideElement searchInput = $("input[name='q']");
    private final SelenideElement results = $("#search");

    public GoogleSearchPage openPage() {
        open("https://www.google.com");
        return this;
    }

    public GoogleSearchPage searchFor(String text) {
        searchInput.setValue(text).pressEnter();
        return this;
    }

    public SelenideElement results() {
        return results;
    }
}
