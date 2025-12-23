import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);

        // Constantes
        /*
         * Las variables que sean final no podran cambiar su contenido
         * durante la ejecución del programa
         */
        final String FECHA_MEDICION = "22/12/2025";
        final String NOMBRE_CANAL = "tv Noticias";
        final int TEMPERATURA_ALERTA_CALOR = 35;
        final int TEMPERATURA_ALERTA_FRIO = 5;
        final double VIENTO_FUERTE = 30.0; 

        // Variables del programa
        double fuerzaViento;
        boolean lluviaDiaAnterior;
        boolean posiblesPrecipitaciones;
        double temperaturaMaximaDiaAnterior;
        double temperaturaMinimaDiaAnterior;
        double promedioTemperatura;
        String horaMedicion;
        double visibilidadKm;
        int temperaturaExacta;
        double temperaturaHoy;

        // Entrada de los datos
        System.out.println("=============================================");
        System.out.println("REPORTE DEL CLIMA - " + NOMBRE_CANAL);
        System.out.println("=============================================");

        System.out.println("Temperatura maxima del dia anterior");
        temperaturaMaximaDiaAnterior = entrada.nextDouble();

        System.out.println("Tempera minima del dia anterior");
        temperaturaMinimaDiaAnterior = entrada.nextDouble();

        System.out.println("Fuerza del viento (Km/h)");
        fuerzaViento = entrada.nextDouble();

        System.out.println("Hubo lluvia el dia anterior?? Responde con (true/false)");
        lluviaDiaAnterior = entrada.nextBoolean();

        System.out.println("Hubo posible precipitaciones?? Responde con (true/false)");
        posiblesPrecipitaciones = entrada.nextBoolean();

        System.out.println("Visibilidad en Km");
        visibilidadKm = entrada.nextDouble();

        System.out.println("Hora de medición");
        horaMedicion = entrada.next();

        // CALCULOS CON OPERADORES ARITMÉTICOS
        promedioTemperatura = (temperaturaMaximaDiaAnterior + temperaturaMinimaDiaAnterior) / 2.0;

        // Casting double a int
        temperaturaExacta = (int) promedioTemperatura;

        // CALCULAR LA TEMPERATURA DEL DIA DE HOY
        temperaturaHoy = promedioTemperatura;

        // OPERADORES LOGICOS PARA ALERTAS
        boolean hayAlertaCalor = temperaturaHoy >= TEMPERATURA_ALERTA_CALOR;
        boolean hayAlertaFrio = temperaturaHoy <= TEMPERATURA_ALERTA_FRIO;
        boolean hayVientoPeligroso = fuerzaViento >= VIENTO_FUERTE;
        boolean hayCondicionesLluvia = lluviaDiaAnterior && posiblesPrecipitaciones;
        boolean hayCondicionesExtremas = hayAlertaCalor || hayAlertaFrio || hayVientoPeligroso;

        // OPERADORES RELACIONALES
        boolean visibilidadBuena = visibilidadKm > 10.0;
        boolean visibilidadMala = visibilidadKm < 5.0;
        boolean temperaturaAgradable = temperaturaHoy >= 18.0 && temperaturaHoy <= 25.0;

        // CALCULOS ADICIONALES
        double variacionTemperatura = temperaturaMaximaDiaAnterior - temperaturaMinimaDiaAnterior;
        double promedioVientoTemperatura = (fuerzaViento + temperaturaHoy) / 2.0;
        int temperaturaRedondeada = (int) temperaturaHoy;

        // MOSTRAR LOS RESULTADOS:
        System.out.println("\n=============================================");
        System.out.println("           RESULTADO DEL ANÁLISIS             ");
        System.out.println("Fecha " + FECHA_MEDICION);
        System.out.println("Hora " + horaMedicion);

        System.out.println("\n--- DATOS DEL DIA ANTERIOR ---");
        System.out.println("Temperatura maxima " + temperaturaMaximaDiaAnterior + " grados");
        System.out.println("Temperatura minima " + temperaturaMinimaDiaAnterior + " grados");
        System.out.println("Promedio " + promedioTemperatura + " grados");
        System.out.println("Promedio exacto " + temperaturaExacta + " grados");
        System.out.println("Variación térmica " + variacionTemperatura + " grados");

        System.out.println("\n--- CONDICIONES ACTUALES ---");
        System.out.println("Fuerza del viento " + fuerzaViento + " Km/h");
        System.out.println("Lluvia dia anterior " + lluviaDiaAnterior);
        System.out.println("Posibles precipitaciones " + posiblesPrecipitaciones);

        System.out.println("\n--- TEMPERATURA PRONOSTICADA PARA HOY ES: ---");
        System.out.println("Temperatura del dia de hoy " + temperaturaHoy + " grados");
        System.out.println("Temperatura redondeada " + temperaturaRedondeada + " grados");

        System.out.println("\n--- ANÁLISIS CON OPERADORES LÓGICOS ---");
        System.out.println("Alerta de calor " + hayAlertaCalor);
        System.out.println("Alerta de frio " + hayAlertaFrio);
        System.out.println("Vientos peligrosos " + hayVientoPeligroso);
        System.out.println("Condiciones de lluvia " + hayCondicionesLluvia);
        System.out.println("Condiciones extremas " + hayCondicionesExtremas);
        System.out.println("Visibilidad buena " + visibilidadBuena);
        System.out.println("Visibilidad mala " + visibilidadMala);
        System.out.println("Temperatura agradable " + temperaturaAgradable);

        System.out.println("\n--- CÁLCULOS ADICIONALES ---");
        System.out.println("Promedio viento temperatura " + promedioVientoTemperatura + " grados");

        System.out.println("\n=============================================");
        System.out.println("REPORTE TERMINADO");
        System.out.println("\n=============================================");

        entrada.close();

    }
}
