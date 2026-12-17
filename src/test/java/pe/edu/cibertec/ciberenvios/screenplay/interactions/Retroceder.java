package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Retroceder implements Interaction {
    public static Retroceder conElBotonDeAndroid() {
        return instrumented(Retroceder.class);
    }

    @Override
    @Step("{0} pulsa Atrás en Android")
    public <T extends Actor> void performAs(T actor) {
        BrowseTheWeb.as(actor).getDriver().navigate().back();
    }
}
