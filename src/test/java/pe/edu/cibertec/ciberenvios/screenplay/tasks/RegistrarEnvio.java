package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import java.util.HashMap;
import java.util.Map;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarFormulario;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.EnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isSelected;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage.*;

public class RegistrarEnvio implements Task {
    public static final String CODIGO_RECORDADO = "codigoDeLaConstancia";

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = new HashMap<>(datos);
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra el paquete, indica el destinatario y confirma el pago")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.ENVIAR),
                WaitUntil.the(DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DESTINO),
                Click.on(ciudad(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(PESO),
                OcultarTeclado.siEstaVisible(),
                DesplazarFormulario.alFinal(),
                Click.on(servicio()),
                WaitUntil.the(servicio(), isSelected()).forNoMoreThan(10).seconds(),
                Click.on(CONTINUAR),
                WaitUntil.the(DESTINATARIO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(datos.get("destinatario")).into(DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(DNI),
                Enter.theValue(datos.get("celular")).into(CELULAR),
                OcultarTeclado.siEstaVisible(),
                DesplazarFormulario.alFinal(),
                Click.on(entrega()),
                WaitUntil.the(entrega(), isSelected()).forNoMoreThan(10).seconds()
        );

        if (entrega() == DOMICILIO) {
            actor.attemptsTo(WaitUntil.the(DIRECCION, isVisible()).forNoMoreThan(15).seconds(),
                    Enter.theValue(datos.get("direccion")).into(DIRECCION),
                    OcultarTeclado.siEstaVisible());
        }

        actor.attemptsTo(Click.on(CONTINUAR), WaitUntil.the(CUPON, isVisible()).forNoMoreThan(15).seconds());
        String cupon = datos.get("cupon");
        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(Enter.theValue(cupon).into(CUPON), OcultarTeclado.siEstaVisible(),
                    Click.on(APLICAR), WaitUntil.the(CUPON_APLICADO, isVisible()).forNoMoreThan(15).seconds());
        }

        actor.attemptsTo(Click.on(pagoVisible(idPago())), Click.on(CONTINUAR),
                WaitUntil.the(EnvioPage.ACEPTAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(EnvioPage.ACEPTAR),
                WaitUntil.the(EnvioPage.CODIGO_CONSTANCIA, isVisible()).forNoMoreThan(15).seconds());
        actor.remember(CODIGO_RECORDADO, Envio.codigoConstancia().answeredBy(actor));
    }

    private Target servicio() {
        return switch (datos.get("servicio")) {
            case "Exprés" -> EXPRES;
            case "Estándar" -> ESTANDAR;
            default -> throw new IllegalArgumentException("Servicio desconocido: " + datos.get("servicio"));
        };
    }

    private Target entrega() {
        return switch (datos.get("entrega")) {
            case "Entrega a domicilio" -> DOMICILIO;
            case "Recojo en agencia" -> AGENCIA;
            default -> throw new IllegalArgumentException("Entrega desconocida: " + datos.get("entrega"));
        };
    }

    private String idPago() {
        return switch (datos.get("pago")) {
            case "Yape" -> "opc_yape";
            case "Tarjeta" -> "opc_tarjeta";
            case "Efectivo en agencia" -> "opc_efectivo";
            default -> throw new IllegalArgumentException("Pago desconocido: " + datos.get("pago"));
        };
    }
}
