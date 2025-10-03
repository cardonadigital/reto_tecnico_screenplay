package co.com.prueba.stepdefinitions;

import co.com.prueba.pages.DatePickerPage;
import co.com.prueba.tasks.OpenDatepickerPage;
import co.com.prueba.tasks.SelectDate;
import co.com.prueba.tasks.SwitchToIframe;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;

public class DatePickerStepDefinitions {

    @Given("the user opens the Datepicker page")
    public void openDatepickerPage() {
        OnStage.theActorCalled("Daniel").attemptsTo(
                OpenDatepickerPage.url(),
                SwitchToIframe.now()
        );
    }

    @When("the user selects day {string} in the current month")
    public void selectDayCurrentMonth(String day) {
        theActorInTheSpotlight().attemptsTo(SelectDate.inCurrentMonth(day));
    }

    @When("the user selects day {string} in the next month")
    public void selectDayNextMonth(String day) {
        theActorInTheSpotlight().attemptsTo(SelectDate.inNextMonth(day));
    }

    @When("the user selects day {string} in the previous month")
    public void selectDayPreviousMonth(String day) {
        theActorInTheSpotlight().attemptsTo(SelectDate.inPreviousMonth(day));
    }

    @Then("the input should contain {string}")
    public void verifyInputValue(String expectedDate) {
        theActorInTheSpotlight().should(
                seeThat("the input value",
                        actor -> DatePickerPage.INPUT_DATEPICKER.resolveFor(actor).getValue(),
                        equalTo(expectedDate))
        );
    }

    @When("the user tries to manually type {string}")
    public void tryManualTyping(String date) {
        DatePickerPage.INPUT_DATEPICKER.resolveFor(theActorInTheSpotlight()).sendKeys(date);
    }

    @Then("the datepicker should not allow manual typing")
    public void verifyManualTypingBlocked() {
        theActorInTheSpotlight().should(
                seeThat("the input is empty",
                        actor -> DatePickerPage.INPUT_DATEPICKER.resolveFor(actor).getValue(),
                        isEmptyString())
        );
    }
}