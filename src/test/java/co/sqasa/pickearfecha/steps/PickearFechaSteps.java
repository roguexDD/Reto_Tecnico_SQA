package co.sqasa.pickearfecha.steps;

import co.sqasa.pickearfecha.pages.PickearFechaPage;
import co.sqasa.pickearfecha.pages.PickearFechaPage;
import net.thucydides.core.annotations.Step;
import static org.junit.Assert.*;

public class PickearFechaSteps {
    PickearFechaPage page;

    public PickearFechaSteps(PickearFechaPage page) {
        this.page = page;
    }

    @Step
    public void abroPaginaPrincipal() {
        page.openUrl("https://jqueryui.com/datepicker/");
    }

    @Step
    public void cambioAlIframeCalendario() {
        page.switchToCalendarIframe();
    }

    @Step
    public void clicCampoFecha() {
        page.openDatepicker();
    }

    @Step
    public void seleccionoDia(String dia) {
        page.selectDay(dia);
    }

    @Step
    public void navegarProximoMes() {
        page.nextMonth();
    }

    @Step
    public void validarFechaEnCampo(String fecha) {
        assertEquals(fecha, page.getInputValue());
    }

    @Step
    public void ingresarFechaManual(String fecha) {
        page.enterDateManually(fecha);
    }

    @Step
    public void campoNoEditable() {
        assertFalse(page.isInputEditable());
    }
}
