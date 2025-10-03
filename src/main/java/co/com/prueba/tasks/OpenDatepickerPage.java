package co.com.prueba.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenDatepickerPage {
    public static Task url() {
        return Task.where("{0} opens the JQuery Datepicker page",
                Open.url("https://jqueryui.com/datepicker/"));
    }
}