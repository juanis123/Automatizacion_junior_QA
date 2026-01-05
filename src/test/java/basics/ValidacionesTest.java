package basics;

public class ValidacionesTest {
    public static void main(String[] args) {

        boolean paginaCarga = false;
        boolean loginExitoso = false;
        boolean botonVisible = false;

        if (paginaCarga) {
            System.out.println("La página cargó correctamente ✅");
        } else {
            System.out.println("La página NO cargó ❌");
        }

        if (loginExitoso) {
        System.out.println("Login OK");
    } else {
        System.out.println("Error de login");
    }
        if (botonVisible) {
            System.out.println("Boton visible oki");
        } else {
            System.out.println("Boton INVISIBLE");
        }
        validarLogin(true);
        validarLogin(false);

        String mensaje = "OK";

        if (mensaje.equals("OK")) {
            System.out.println("Correcto");
        }

        String mensajeActual = "Login exitoso";
        String mensajeEsperado = "Login exitoso";

        if (mensajeActual.equals(mensajeEsperado)) {
            System.out.println("Mensaje correcto");
        } else {
            System.out.println("Mensaje incorrecto");
        }

}

    static void validarLogin (boolean loginExitoso) {
        if (loginExitoso) {
        System.out.println("Login oki");
        } else {
                System.out.println("Login malo");
        }
    }


}

