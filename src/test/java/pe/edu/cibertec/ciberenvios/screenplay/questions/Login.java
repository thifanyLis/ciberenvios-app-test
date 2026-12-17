package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {
    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> saludo() {
        return Text.of(InicioPage.SALUDO);
    }

    public static Question<Boolean> formularioVisible() {
        return Visibility.of(LoginPage.INGRESAR);
    }

    public static Question<String> mensaje(String campo) {
        return Text.of(switch (campo) {
            case "usuario" -> LoginPage.ERROR_USUARIO;
            case "clave" -> LoginPage.ERROR_CLAVE;
            case "login" -> LoginPage.ERROR_LOGIN;
            default -> throw new IllegalArgumentException("Campo de login desconocido: " + campo);
        });
    }
}
