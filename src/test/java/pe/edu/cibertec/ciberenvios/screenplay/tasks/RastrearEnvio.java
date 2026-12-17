package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Retroceder;
import pe.edu.cibertec.ciberenvios.screenplay.ui.EnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {
    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio desdeInicio(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    public static RastrearEnvio desdeLaConstancia() {
        return instrumented(RastrearEnvio.class, "");
    }

    @Override
    @Step("{0} rastrea el envío desde Inicio")
    public <T extends Actor> void performAs(T actor) {
        String codigoBuscado = codigo;
        if (codigoBuscado.isEmpty()) {
            codigoBuscado = actor.recall(RegistrarEnvio.CODIGO_RECORDADO);
            actor.attemptsTo(Retroceder.conElBotonDeAndroid());
        }
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(codigoBuscado).into(InicioPage.CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.RASTREAR),
                WaitUntil.the(EnvioPage.ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
