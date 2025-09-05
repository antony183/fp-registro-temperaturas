import java.util.Random;

public class Temperaturas {
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int[] semanas = {1, 2};

        // Matriz 3D: [ciudad][dia][semana]
        int[][][] temperaturas = new int[ciudades.length][dias.length][semanas.length];

        Random rand = new Random();

        // Llenar la matriz con valores aleatorios (15 a 35 grados)
        for (int i = 0; i < ciudades.length; i++) {
            for (int j = 0; j < dias.length; j++) {
                for (int k = 0; k < semanas.length; k++) {
                    temperaturas[i][j][k] = rand.nextInt(21) + 15; // 15-35
                }
            }
        }

        // Mostrar datos
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Ciudad: " + ciudades[i]);
            for (int k = 0; k < semanas.length; k++) {
                System.out.print("  Semana " + semanas[k] + ": ");
                for (int j = 0; j < dias.length; j++) {
                    System.out.print(temperaturas[i][j][k] + " ");
                }
                System.out.println();
            }
        }

        // Calcular promedios
        System.out.println("\nPromedios de temperatura:");
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Ciudad: " + ciudades[i]);
            for (int k = 0; k < semanas.length; k++) {
                int suma = 0;
                for (int j = 0; j < dias.length; j++) {
                    suma += temperaturas[i][j][k];
                }
                double promedio = (double) suma / dias.length;
                System.out.printf("  Semana %d: %.2f °C%n", semanas[k], promedio);
            }
        }
    }
}
