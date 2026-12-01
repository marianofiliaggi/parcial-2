import java.util.Random;

public class mariano {

    public static void main(String[] args) {

        // ==========================================
        // 1. INICIALIZACION
        // ==========================================

        Random azar = new Random();

        int dias = 0;

        double distancia = 350;

        System.out.println("DIARIO DEL VIAJE DE MARCO");
        System.out.println("=========================");


        // ==========================================
        // 2. BUCLE PRINCIPAL DEL VIAJE
        // ==========================================

        while (distancia > 0) {

            dias++;

            System.out.println("DIA " + dias);


            // ==========================================
            // 3. VARIABLES DIARIAS DE MARCO
            // ==========================================

            double velocidadMarco = 10 + azar.nextDouble() * 5;

            double horasMarco = 8 + azar.nextDouble() * 2;


            // ==========================================
            // 4. CLIMA DE MARCO
            // ==========================================

            int climaMarco = azar.nextInt(100) + 1;

            if (climaMarco <= 60) {

                System.out.println("Ha hecho un buen dia");

            } else if (climaMarco <= 90) {

                System.out.println("Ha llovido un poco");

                velocidadMarco = velocidadMarco * 0.75;

            } else {

                System.out.println("¡Ha llovido muchisimo!");

                velocidadMarco = velocidadMarco * 0.25;

            }

            // Distancia recorrida durante el dia
            double recorrido = velocidadMarco * horasMarco;

            distancia = distancia - recorrido;

            System.out.println("Marco ha recorrido " + recorrido + " km");
            System.out.println("Le quedan " + Math.max(0, distancia) + " km");
            System.out.println("----------------------------------");

        }

        System.out.println("Marco ha terminado su viaje");
        System.out.println("Numero de dias: " + dias);

    }
}
