package documentacion;

public class contraseña {

    /**
     *
     * @param contraseña La cadena de texto a validar como contraseña.
     * @return estado dependiendo de si se cumplen las condiciones o no
     */
    public boolean esValida(String contraseña) {
        if (contraseña == null) {
            return false;
        }

        // tiene que ser entre 1 y 16 digitos
        int tamaño = contraseña.length();
        if (tamaño < 8 || tamaño > 16) {
            return false;
        }

        boolean mayuscula = false;
        boolean minuscula = false;
        boolean numero = false;

        // revisa las condiciones
        for (char c : contraseña.toCharArray()) {
            if (Character.isUpperCase(c)) {
                mayuscula = true;
            } else if (Character.isLowerCase(c)) {
                minuscula = true;
            } else if (Character.isDigit(c)) {
                numero = true;
            }

            // Si se cumplen las condiciones salimos del bucle
            if (mayuscula && minuscula && numero) {
                break;
            }
        }

        // 2, 3 y 4. Comprueba que se cumplen todas las reglas de contenido
        return mayuscula && minuscula && numero;
    }
}

/*
 * comentario para profesor, no hemos dado el como detectar si una letra es
 * mayuscula/minuscula/digito
 * todo el bucle for esta sacado de internet
 */
