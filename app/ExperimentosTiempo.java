package tp.app;

import tp.algoritmos.Ordenamientos;
import tp.datos.DatosIniciales;
import tp.modelo.Expedicion;

public class ExperimentosTiempo {

    public static void main(String[] args) {
        int[] expediciones = {1000, 5000, 7500, 10000, 15000};
        int criterio = Ordenamientos.PUNTAJE; // Criterio 1: Puntaje (con desempate por tiempo)
        for (int escenario = 1; escenario <= 3; escenario++) {
            if (escenario == 1) {
                System.out.println("\n=== ESCENARIO 1: DATOS DESORDENADOS ===");
            } else if (escenario == 2) {
                System.out.println("\n=== ESCENARIO 2: DATOS INICIALMENTE ORDENADOS ===");
            } else {
                System.out.println("\n=== ESCENARIO 3: DATOS ORDENADOS EN SENTIDO INVERSO ===");
            }

            System.out.println("Cantidad\tFuerza Bruta (ms)\tQuickSort (ms)");

            for (int i = 0; i < expediciones.length; i++) {
                int n = expediciones[i];

                // Generamos el lote base reproducible con semilla fija
                Expedicion[] base = DatosIniciales.crearExpediciones(n, 50L);

                if (escenario == 2) {
                    // Ordenamos previamente el arreglo
                    Ordenamientos.ordenarDivideVenceras(base, criterio);
                } else if (escenario == 3) {
                    // Ordenamos y luego invertimos el orden de los elementos
                    Ordenamientos.ordenarDivideVenceras(base, criterio);
                    for (int j = 0; j < base.length / 2; j++) {
                        Expedicion aux = base[j];
                        base[j] = base[base.length - 1 - j];
                        base[base.length - 1 - j] = aux;
                    }
                }

                // Clonamos para que ambos algoritmos reciban exactamente la misma entrada
                Expedicion[] copiaFB = base.clone();
                Expedicion[] copiaQS = base.clone();

                // Ejecutamos, medimos en nanosegundos y convertimos a milisegundos
                long nanosFB = Ordenamientos.ordenarFuerzaBruta(copiaFB, criterio);
                long nanosQS = Ordenamientos.ordenarDivideVenceras(copiaQS, criterio);

                double msFB = nanosFB / 1_000_000.0;
                double msQS = nanosQS / 1_000_000.0;

                System.out.printf("%d\t\t%.4f ms\t\t%.4f ms\n", n, msFB, msQS);
            }
        }
    }
}