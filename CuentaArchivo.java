// programa que abre un archivo de texto y cuenta las palabras que hay por cada línea sencillo

import java.io.*;
import java.util.Scanner;

public class CuentaArchivo {

    private int palabras;
    private int caracteres;
    private int lineas;

    // Constructor
    public CuentaArchivo() {
        this.palabras = 0;
        this.caracteres = 0;
        this.lineas = 0;
    }

    // Método para analizar el archivo
    public void analizarArchivo(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                // Contar líneas
                lineas++;

                // Contar caracteres (incluyendo espacios)
                caracteres += linea.length();

                // Contar palabras
                if (!linea.trim().isEmpty()) {
                    // Dividir la línea en palabras y contar
                    String[] palabrasEnLinea = linea.trim().split("\\s+");
                    palabras += palabrasEnLinea.length;
                }
            }

            // Mostrar resultados
            mostrarResultados();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Método para mostrar resultados
    public void mostrarResultados() {
        System.out.println("Palabras: " + palabras);
        System.out.println("Caracteres: " + caracteres);
        System.out.println("Líneas: " + lineas);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el nombre del archivo: ");
        String nombreArchivo = scanner.nextLine();

        CuentaArchivo cuentaArchivo = new CuentaArchivo();
        cuentaArchivo.analizarArchivo(nombreArchivo);
    }
}