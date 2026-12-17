package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import java.util.Map;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarFormulario implements Interaction {
    public static DesplazarFormulario alFinal() {
        return instrumented(DesplazarFormulario.class);
    }

    @Override
    @Step("{0} desplaza el formulario hasta el final")
    public <T extends Actor> void performAs(T actor) {
        JavascriptExecutor driver = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        RemoteWebElement formulario = (RemoteWebElement) RegistroPage.FORMULARIO.resolveFor(actor).getWrappedElement();
        Map<String, Object> gesto = Map.of("elementId", formulario.getId(), "direction", "down", "percent", 1.0);
        for (int intento = 0; intento < 3; intento++) {
            if (!Boolean.TRUE.equals(driver.executeScript("mobile: scrollGesture", gesto))) {
                return;
            }
        }
    }
}
