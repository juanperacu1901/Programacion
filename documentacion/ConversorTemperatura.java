package documentacion;

/**
 * Es un conversor de temperatura (celsius a fahrenhei)
 * 
 * @param celsius para convertirlo a fahrenheit
 * @return La temperatura redondeada en fahrenheit
 */
public class ConversorTemperatura {
    public static double convensor(double celsius) {
        /**
         * La formula es celsius * (9/5) + 32
         */
        double fahrenheit = celsius * 1.8 + 32;
        /**
         * redondeamos el valor tal y como pide el ejercicio
         */
        return Math.round(fahrenheit * 100) / 100;
        /**
         * Devolvemos el valor
         */
    }
}
