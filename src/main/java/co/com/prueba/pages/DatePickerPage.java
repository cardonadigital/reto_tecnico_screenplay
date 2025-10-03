package co.com.prueba.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class DatePickerPage {
    public static final Target INPUT_DATEPICKER =
            Target.the("datepicker input").located(By.id("datepicker"));

    public static final Target NEXT_MONTH_BTN =
            Target.the("next month button").located(By.className("ui-icon-circle-triangle-e"));

    public static final Target PREV_MONTH_BTN =
            Target.the("previous month button").located(By.className("ui-icon-circle-triangle-w"));

    public static Target DAY(String day) {
        return Target.the("day " + day).located(By.cssSelector("[data-date='" + day + "']"));
    }
}
