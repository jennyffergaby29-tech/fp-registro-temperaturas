/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrotemperaturas1;

/**
 *
 * @author Master
 */
public class RegistroTemperaturas1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil"};

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        int semanas = 2;

        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas; s++) {
                for (int d = 0; d < dias.length; d++) {
                    temperaturas[c][d][s] = 15 + Math.random() * 20; // valores entre 15 y 35
                }
            }
        }

        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("\nCiudad: " + ciudades[c]);

            for (int s = 0; s < semanas; s++) {
                double suma = 0;

                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }

                double promedio = suma / dias.length;
                System.out.printf("Semana %d - Promedio: %.2f °C%n", (s + 1), promedio);
            }
        }
    }
}    
    

