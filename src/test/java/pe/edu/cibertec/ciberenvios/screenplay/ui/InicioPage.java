package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {
    public static final Target SALUDO = Target.the("saludo de Inicio").located(AppiumBy.id("lbl_bienvenida"));
    public static final Target CODIGO = Target.the("campo de código de rastreo").located(AppiumBy.id("inp_codigo"));
    public static final Target RASTREAR = Target.the("botón Rastrear").located(AppiumBy.id("btn_rastrear"));
    public static final Target ENVIAR = Target.the("botón Enviar paquete").located(AppiumBy.id("btn_enviar"));
}
