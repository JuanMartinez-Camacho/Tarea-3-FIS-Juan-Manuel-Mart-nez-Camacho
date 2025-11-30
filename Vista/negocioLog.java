package Vista;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class negocioLog {
    private static final String ARCHIVO_LOG = "C:\\Users\\lolis\\OneDrive\\Escritorio\\negocioLog.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void registrarAccion(String accion) {
        try (FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
             PrintWriter pw = new PrintWriter(fw)) {

            String fechaHora = LocalDateTime.now().format(formatter);
            String registro = String.format("[%s] - %s", fechaHora, accion);

            pw.println(registro);
            System.out.println("Acción registrada: " + accion);

        } catch (IOException e) {
            System.out.println("Error al escribir en el log: " + e.getMessage());
        }
    }
}

