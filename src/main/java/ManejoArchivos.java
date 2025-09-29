import java.io.*;

public class ManejoArchivos {
    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "mis_notas.txt";
        
        try {
            // 1. Escribir en el archivo
            System.out.println("Escribiendo en el archivo...");
            escribirArchivo(nombreArchivo);
            
            // 2. Leer el archivo
            System.out.println("\nLeyendo el archivo...");
            leerArchivo(nombreArchivo);
            
        } catch (IOException e) {
            System.err.println("Error al trabajar con el archivo: " + e.getMessage());
        }
    }
    
    /**
     * Escribe varias líneas de texto en un archivo
     * @param nombreArchivo Nombre del archivo a escribir
     * @throws IOException Si ocurre un error de E/S
     */
    private static void escribirArchivo(String nombreArchivo) throws IOException {
        // Usando try-with-resources para asegurar el cierre automático de recursos
        try (FileWriter fw = new FileWriter(nombreArchivo);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Escribiendo tres líneas de notas personales
            pw.println("Nota 1: Hoy aprendi sobre el manejo de archivos en Java.");
            pw.println("Nota 2: Es importante cerrar los recursos despues de usarlos.");
            pw.println("Nota 3: El manejo de excepciones es clave para programas robustos.");
            
            System.out.println("Archivo creado exitosamente con las notas.");
        }
    }
    
    /**
     * Lee un archivo de texto línea por línea
     * @param nombreArchivo Nombre del archivo a leer
     * @throws IOException Si ocurre un error de E/S
     */
    private static void leerArchivo(String nombreArchivo) throws IOException {
        // Usando try-with-resources para asegurar el cierre automático de recursos
        try (FileReader fr = new FileReader(nombreArchivo);
             BufferedReader br = new BufferedReader(fr)) {
            
            String linea;
            int contador = 1;
            
            // Leyendo el archivo línea por línea
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota " + contador + ": " + linea);
                contador++;
            }
        }
    }
}