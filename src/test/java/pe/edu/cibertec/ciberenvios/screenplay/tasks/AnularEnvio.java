package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.EnvioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {
    private final boolean confirmar;

    public AnularEnvio(boolean confirmar) {
        this.confirmar = confirmar;
    }

    public static AnularEnvio confirmando() {
        return instrumented(AnularEnvio.class, true);
    }

    public static AnularEnvio solicitando() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} solicita la anulación del envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(WaitUntil.the(EnvioPage.ANULAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(EnvioPage.ANULAR));
        if (confirmar) {
            actor.attemptsTo(WaitUntil.the(EnvioPage.ACEPTAR, isVisible()).forNoMoreThan(15).seconds(),
                    Click.on(EnvioPage.ACEPTAR));
        }
    }
}
