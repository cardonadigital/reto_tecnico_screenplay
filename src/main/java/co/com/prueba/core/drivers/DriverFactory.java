package co.com.prueba.core.drivers;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class DriverFactory extends PageObject {

    @Managed(driver = "chrome")
    WebDriver driver;

    public WebDriver getDriverInstance() {
        return driver;
    }
}