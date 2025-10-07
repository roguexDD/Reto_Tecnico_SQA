package co.sqasa.pickearfecha.definitions;


import co.sqasa.pickearfecha.pages.PickearFechaPage;
import co.sqasa.pickearfecha.steps.PickearFechaSteps;
import io.cucumber.java.en.*;

public class PickearFechaStepsDefinitions {
    PickearFechaPage page = new PickearFechaPage(null); // Serenity crea el driver
    PickearFechaSteps steps = new PickearFechaSteps(page);

    @Given("abro la página principal de JQuery Datepicker")
    public void abroPaginaPrincipal() {
        steps.abroPaginaPrincipal();
    }

    @When("cambio al iframe donde se encuentra el calendario")
    public void cambioAlIframeCalendario() {
        steps.cambioAlIframeCalendario();
    }

    @When("hago clic en el campo selección de fecha")
    public void clicCampoFecha() {
        steps.clicCampoFecha();
    }

    @When("selecciono el día {string} del mes actual")
    public void seleccionoDiaMesActual(String dia) {
        steps.seleccionoDia(dia);
    }

    @When("navego al próximo mes")
    public void navegarProximoMes() {
        steps.navegarProximoMes();
    }

    @When("selecciono el día {string} del próximo mes")
    public void seleccionoDiaProximoMes(String dia) {
        steps.seleccionoDia(dia);
    }

    @Then("valido que la fecha seleccionada aparece en el campo de texto")
    public void validarFechaCampo() {
        // Aquí deberías capturar y validar el valor esperado
    }

    @When("intento ingresar una fecha manualmente en el campo de texto")
    public void ingresarFechaManual() {
        steps.ingresarFechaManual("01/01/2020");
    }

    @Then("valido que no se permite la edición manual, solo desde el calendario")
    public void validarCampoNoEditable() {
        steps.campoNoEditable();
    }
}
