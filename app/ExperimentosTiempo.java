package tp.app;

import tp.algoritmos.Ordenamientos;
import tp.datos.DatosIniciales;
import tp.modelo.Expedicion;

public class ExperimentosTiempo {

    public static void main(String[] args) {
        int[] cantidades = {1000, 5000, 7500, 10000, 15000};
        int criterio = Ordenamientos.PUNTAJE;

        for (int esc = 1; esc <= 3; esc++) {
            String titulo = "";
            if (esc == 1) {
                titulo = "ESCENARIO 1: DESORDENADOS";
            } else if (esc == 2) {
                titulo = "ESCENARIO 2: ORDENADOS";
            } else {
                titulo = "ESCENARIO 3: INVERTIDOS";
            }

            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println(titulo);
            System.out.println("--------------------------------------------------");
            System.out.println("cantidades       | Fuerza Bruta (ms) | QuickSort (ms)");
            System.out.println("--------+-------------------+---------------");

            for (int n : cantidades) {
                Expedicion[] base = DatosIniciales.crearExpediciones(n, 50L);

                if (esc == 2) {
                    Ordenamientos.ordenarDivideVenceras(base, criterio);
                }

                if (esc == 3) {
                    Ordenamientos.ordenarDivideVenceras(base, criterio);
                    int izq = 0;
                    int der = base.length - 1;
                    while (izq < der) {
                        Expedicion tmp = base[izq];
                        base[izq] = base[der];
                        base[der] = tmp;
                        izq++;
                        der--;
                    }
                }

                Expedicion[] entradaFB = base.clone();
                Expedicion[] entradaQS = base.clone();

                long tiempoFB = Ordenamientos.ordenarFuerzaBruta(entradaFB, criterio);
                long tiempoQS = Ordenamientos.ordenarDivideVenceras(entradaQS, criterio);

                double msFB = tiempoFB / 1000000.0;
                double msQS = tiempoQS / 1000000.0;

                String fila = n + " | " + msFB + " ms | " + msQS + " ms";
                System.out.println(fila);
            }
        }
    }
}