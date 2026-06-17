package pl.pzajac.base;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.logevents.SelenideLogger.addListener;

public class BaseTest {

    @BeforeMethod
    public void setup() {

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";

        addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );
    }
}
