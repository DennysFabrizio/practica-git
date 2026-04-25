    import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SaludoConFecha {
    public static void main(String[] args) {
        // Obtener fecha y hora actual
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        // Mostrar saludo
        System.out.println("¡Hola, GitHub!");
        System.out.println("Fecha y hora actual: " + ahora.format(formateador));
        
        // Mostrar mensaje personalizado
        System.out.println("\n¡Primer programa subido a GitHub desde Git Bash!");
    }
}