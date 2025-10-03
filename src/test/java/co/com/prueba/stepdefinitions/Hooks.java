package co.com.prueba.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import net.thucydides.core.annotations.Managed;

public class Hooks {

    @Managed
    WebDriver driver;

    private Actor daniel = Actor.named("Daniel");

    @Before
    public void setUp() {
        // Inicializamos el stage y registramos al actor
        OnStage.setTheStage(new OnlineCast());
        daniel.can(BrowseTheWeb.with(driver));
        OnStage.theActorCalled("Daniel");
        System.out.println("🚀 Driver abierto y actor listo.");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🛑 Driver cerrado.");
        }
    }
}