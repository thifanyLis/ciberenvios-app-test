package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnvioStepDefinitions {
    @When("registra un envío con los siguientes datos")
    public void registra(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void verificaConstancia(String monto) {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_RECORDADO);
        actor.attemptsTo(Ensure.that(Envio.montoConstancia()).isEqualTo(monto),
                Ensure.that(codigo).matches("ENV-[0-9]+"));
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaRegistrado() {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.desdeLaConstancia());
    }

    @When("rastrea el envío {string} desde Inicio")
    public void rastreaCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.desdeInicio(codigo));
    }

    @Then("el envío debería estar {string}")
    public void verificaEstado(String estado) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envio.estado()).isEqualTo(estado));
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void verificaCodigo() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_RECORDADO);
        actor.attemptsTo(Ensure.that(Envio.codigoDetalle()).isEqualTo(codigo));
    }

    @Then("debería ver el mapa de la ruta")
    public void verificaMapa() {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envio.mapaVisible()).isTrue());
    }

    @When("confirma la anulación del envío")
    public void confirmaAnulacion() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.confirmando());
    }

    @When("intenta anular el envío")
    public void intentaAnular() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.solicitando());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void verificaMensajeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envio.mensajeAnulacion()).isEqualTo(mensaje));
    }
}
