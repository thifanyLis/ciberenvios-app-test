package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class EnvioPage {
    public static final Target MONTO_CONSTANCIA = enConstancia("monto de la constancia", "lbl_monto");
    public static final Target CODIGO_CONSTANCIA = Target.the("código de la constancia").located(AppiumBy.id("lbl_codigo"));
    public static final Target CODIGO_DETALLE = Target.the("código del detalle").located(AppiumBy.id("lbl_codigo"));
    public static final Target ESTADO = Target.the("estado del envío").located(AppiumBy.id("lbl_estado"));
    public static final Target MAPA = Target.the("mapa de la ruta").located(AppiumBy.id("bloque_mapa"));
    public static final Target ANULAR = Target.the("botón Anular envío").located(AppiumBy.id("btn_anular"));
    public static final Target ERROR_ANULACION = Target.the("mensaje de anulación").located(AppiumBy.id("err_anular"));
    public static final Target ACEPTAR = Target.the("botón Aceptar del diálogo").located(AppiumBy.id("android:id/button1"));

    private static Target enConstancia(String nombre, String id) {
        return Target.the(nombre).located(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\"))"
                        + ".scrollIntoView(new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/" + id + "\"))"));
    }
}
