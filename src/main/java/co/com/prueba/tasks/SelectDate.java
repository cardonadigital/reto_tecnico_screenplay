package co.com.prueba.tasks;

import co.com.prueba.pages.DatePickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SelectDate implements Task {

    private final String day;
    private final String month;

    public SelectDate(String day, String month) {
        this.day = day;
        this.month = month;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Open the input first
        actor.attemptsTo(Click.on(DatePickerPage.INPUT_DATEPICKER));

        // Navigate month if needed
        if ("next".equalsIgnoreCase(month)) {
            actor.attemptsTo(Click.on(DatePickerPage.NEXT_MONTH_BTN));
        } else if ("prev".equalsIgnoreCase(month)) {
            actor.attemptsTo(Click.on(DatePickerPage.PREV_MONTH_BTN));
        }

        // Select the day
        actor.attemptsTo(Click.on(DatePickerPage.DAY(day)));
    }

    public static SelectDate inCurrentMonth(String day) {
        return instrumented(SelectDate.class, day, null);
    }

    public static SelectDate inNextMonth(String day) {
        return instrumented(SelectDate.class, day, "next");
    }

    public static SelectDate inPreviousMonth(String day) {
        return instrumented(SelectDate.class, day, "prev");
    }

    public static SelectDate custom(String day, String month) {
        return instrumented(SelectDate.class, day, month);
    }
}
