import java.util.ArrayList;
import java.util.List;

public class MotorReportes {
    private List<Exportable> exportadores = new ArrayList<>();

    public void registrar(Exportable exportador) {
        exportadores.add(exportador);
    }

    // Exporta el mismo contenido a todos los formatos registrados
    public int exportarTodos(String contenido) {
        System.out.println("[MOTOR] Exportando reporte a " + exportadores.size() + " formatos...\n");
        int exitosas = 0;
        for (Exportable e : exportadores) {
            System.out.println("[MOTOR] -> " + e.getFormato() + " (." + e.getExtension() + ")");
            try {
                e.exportar(contenido); // cada formato aplica su propia transformación
                exitosas++;
            } catch (IllegalArgumentException ex) {
                // Un formato que falla no detiene a los demás
                System.out.println("[MOTOR] Falló la exportación a " + e.getFormato() + ": " + ex.getMessage());
            }
            System.out.println();
        }
        System.out.println("[MOTOR] Exportaciones exitosas: " + exitosas + " de " + exportadores.size());
        return exitosas;
    }
}