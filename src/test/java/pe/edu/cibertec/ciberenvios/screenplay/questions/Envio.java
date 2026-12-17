package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.EnvioPage;

public class Envio {
    public static Question<String> codigoConstancia() { return Text.of(EnvioPage.CODIGO_CONSTANCIA); }
    public static Question<String> codigoDetalle() { return Text.of(EnvioPage.CODIGO_DETALLE); }
    public static Question<String> montoConstancia() { return Text.of(EnvioPage.MONTO_CONSTANCIA); }
    public static Question<String> estado() { return Text.of(EnvioPage.ESTADO); }
    public static Question<String> mensajeAnulacion() { return Text.of(EnvioPage.ERROR_ANULACION); }
    public static Question<Boolean> mapaVisible() { return Visibility.of(EnvioPage.MAPA); }
}
