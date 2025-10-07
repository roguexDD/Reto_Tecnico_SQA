package co.sqasa.pickearfecha.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class PickearFechaPage extends PageObject {
    public PickearFechaPage(WebDriver driver) {
        super(driver);
    }

    public void switchToCalendarIframe() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector(".demo-frame")));
    }

    public void openDatepicker() {
        $(By.id("datepicker")).click();
    }

    public void selectDay(String day) {
        $(By.xpath("//a[text()='" + day + "']")).click();
    }

    public void nextMonth() {
        $(By.cssSelector(".ui-datepicker-next")).click();
    }

    public String getInputValue() {
        return $(By.id("datepicker")).getValue();
    }

    public void enterDateManually(String date) {
        $(By.id("datepicker")).typeAndTab(date);
    }

    public boolean isInputEditable() {
        return $(By.id("datepicker")).isEnabled() && $(By.id("datepicker")).isCurrentlyVisible();
    }
}
