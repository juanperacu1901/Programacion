package documentacion;

public class calculadoraNotas {

    /**
     * 
     * @param nota de tipo double
     * @return El valor de su calificacion ej 8 = notable
     */
    public static String calificacion(double nota) {
        /**
         * Determinamos si la nota es correcta
         */
        if (nota < 0 || nota > 10) {
            return "Nota Erronea";
        }
        /**
         * Determinamos en que rango se encuentra la nota
         */
        if (nota < 5.0) {
            return "Suspenso";
        } else if (nota <= 7.0) {
            return "Aprobado";
        } else if (nota <= 9.0) {
            return "notable";
        } else {
            return "sobresaliente";
        }
    }
    /**
     * Final
     */
}
