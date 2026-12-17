package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {
    public static final Target FORMULARIO = Target.the("formulario desplazable").located(AppiumBy.id("scroll"));
    public static final Target DESTINO = Target.the("ciudad de destino").located(AppiumBy.id("spn_destino"));
    public static final Target PESO = Target.the("peso del paquete").located(AppiumBy.id("inp_peso"));
    public static final Target ESTANDAR = Target.the("servicio estándar").located(AppiumBy.id("opc_estandar"));
    public static final Target EXPRES = Target.the("servicio exprés").located(AppiumBy.id("opc_expres"));
    public static final Target CONTINUAR = Target.the("botón de avance del registro").located(AppiumBy.id("btn_continuar"));
    public static final Target DESTINATARIO = Target.the("nombre del destinatario").located(AppiumBy.id("inp_destinatario"));
    public static final Target DNI = Target.the("DNI del destinatario").located(AppiumBy.id("inp_dni"));
    public static final Target CELULAR = Target.the("celular del destinatario").located(AppiumBy.id("inp_celular"));
    public static final Target AGENCIA = Target.the("recojo en agencia").located(AppiumBy.id("opc_agencia"));
    public static final Target DOMICILIO = Target.the("entrega a domicilio").located(AppiumBy.id("opc_domicilio"));
    public static final Target DIRECCION = Target.the("dirección de entrega").located(AppiumBy.id("inp_direccion"));
    public static final Target CUPON = enFormulario("campo cupón", "inp_cupon");
    public static final Target APLICAR = enFormulario("botón Aplicar cupón", "btn_aplicar");
    public static final Target CUPON_APLICADO = Target.the("confirmación del cupón").located(AppiumBy.id("lbl_cupon_aplicado"));

    public static Target ciudad(String nombre) {
        return Target.the("ciudad " + nombre).located(AppiumBy.xpath(
                "//*[@resource-id='edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion' and @text='" + nombre + "']"));
    }

    public static Target pagoVisible(String id) {
        return enFormulario("método de pago " + id, id);
    }

    private static Target enFormulario(String nombre, String id) {
        return Target.the(nombre).located(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/scroll\"))"
                        + ".scrollIntoView(new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/" + id + "\"))"));
    }
}
