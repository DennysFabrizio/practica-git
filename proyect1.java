import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SaludoConFecha {
    public static void main(String[] args) {
        // Obtener fecha y hora actual
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        // Mostrar saludo
        System.out.println("¡Hola, GitHub! ESTA ES UNA MODIFICACIÓN NUEVA");
        System.out.println("Fecha y hora actual: " + ahora.format(formateador));
        
        // Mostrar mensaje personalizado
        System.out.println("\nEjercicio 5 completado: ciclo add -> commit -> push");
        System.out.println("Archivo modificado exitosamente!");
    }
}