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


            // ==========================================
            // 5. COMPORTAMIENTO DE AMEDIO
            // ==========================================

            int cansancio = azar.nextInt(100) + 1;

            if (cansancio <= 25) {

                System.out.println("¡Amedio se ha cansado!");

                velocidadMarco = velocidadMarco * 0.90;

            }


            int escape = azar.nextInt(100) + 1;

            if (escape <= 15) {

                System.out.println("¡He perdido tiempo buscando a Amedio!");

                horasMarco = horasMarco - 2;

            }


            // ==========================================
            // 6. CALCULO DEL AVANCE DE MARCO
            // ==========================================

            double avanceMarco = velocidadMarco * horasMarco;

            System.out.printf(
                "Avance %.2f horas a %.2f Km/h recorriendo %.2f Km%n",
                horasMarco, velocidadMarco, avanceMarco
            );


            // ==========================================
            // 7. VIAJE DE LA MADRE
            // ==========================================

            double velocidadMadre = 6 + azar.nextDouble() * 3;

            double horasMadre = 6 + azar.nextDouble() * 3;

            int climaMadre = azar.nextInt(100) + 1;

            double avanceMadre;

            if (climaMadre <= 60) {

                System.out.println("A mama le ha hecho un buen dia");

                avanceMadre = velocidadMadre * horasMadre;

            } else if (climaMadre <= 90) {

                System.out.println("A mama le ha llovido un poco");

                velocidadMadre = velocidadMadre * 0.75;

                avanceMadre = velocidadMadre * horasMadre;

            } else {

                System.out.println("¡A mama le ha llovido muchisimo!");

                velocidadMadre = velocidadMadre * 0.50;

                avanceMadre = velocidadMadre * horasMadre;

            }


            System.out.printf(
                "Mama pudo avanzar %.2f horas a %.2f Km/h recorriendo %.2f Km%n",
                horasMadre, velocidadMadre, avanceMadre
            );


            // ==========================================
            // 8. ACTUALIZAMOS LA DISTANCIA
            // ==========================================

            distancia = distancia - avanceMarco - avanceMadre;


            // ==========================================
            // 9. EXTENSION 2: AYUDA A MARCO
            // ==========================================

            if (distancia > 0 && distancia < 50) {

                int ayuda = azar.nextInt(100) + 1;

                if (ayuda <= 50) {

                    System.out.println(
                        "¡A Marco le dicen que han visto a su mama!"
                    );

                    System.out.println("¡Marco rompe a correr!");

                    avanceMarco = avanceMarco + 25;

                    distancia = distancia - 25;

                }

            }


            // ==========================================
            // 10. MOSTRAMOS LA DISTANCIA FINAL DEL DIA
            // ==========================================

            if (distancia < 0) {

                distancia = 0;

            }

            System.out.printf(
                "Al final del dia %d la distancia entre Marco y su Madre es de %.2f Km%n",
                dias, distancia
            );

            System.out.println(
                "- - - - - - - - - - - - - - - - - - - - - - - -"
            );

        }


        // ==========================================
        // 11. FINAL DEL VIAJE
        // ==========================================

        System.out.println();

        System.out.println(
            "************************************************************"
        );

        System.out.println(
            "Al final del dia " + dias + " Marco encuentra a su madre!!!"
        );

        System.out.println(
            "************************************************************"
        );

    }

}
