package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {
    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoDeAna(Actor actor) {
        actor.attemptsTo(AbrirCiberEnvios.enElLogin(), IniciarSesion.con("ana", "Cibertec123"));
    }

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.con(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void verificaSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Login.saludo()).isEqualTo(saludo));
    }

    @Then("debería ver el mensaje de login {string} en {string}")
    public void verificaMensaje(String mensaje, String campo) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Login.mensaje(campo)).isEqualTo(mensaje));
    }

    @Then("debería permanecer en la pantalla de inicio de sesión")
    public void verificaPantallaLogin() {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Login.formularioVisible()).isTrue());
    }
}
