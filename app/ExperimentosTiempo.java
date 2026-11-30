package tp.app;

import tp.algoritmos.Ordenamientos;
import tp.datos.DatosIniciales;
import tp.modelo.Expedicion;

public class ExperimentosTiempo {

    public static void main(String[] args) {
        int[] cantidades = {1000, 5000, 7500, 10000, 15000};
        int criterio = Ordenamientos.PUNTAJE;
        // tomamos los 3 ejemplos de escenarios: desordenados, ordenados e invertidos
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
                //desordenado 
                Expedicion[] base = DatosIniciales.crearExpediciones(n, 50L);
                 //ordenado
                if (esc == 2) {
                    Ordenamientos.ordenarDivideVenceras(base, criterio);
                }
                //invertido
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
                // clono para que no se pisen los arreglos mientras se ordena cada uno
                long tiempoFB = Ordenamientos.ordenarFuerzaBruta(entradaFB, criterio);
                long tiempoQS = Ordenamientos.ordenarDivideVenceras(entradaQS, criterio);
                // paso de ns a ms
                double msFB = tiempoFB / 1000000.0;
                double msQS = tiempoQS / 1000000.0;

                String fila = n + " | " + msFB + " ms | " + msQS + " ms";
                System.out.println(fila);
            }
        }
    }
}