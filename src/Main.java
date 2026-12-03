public class Main {
    public static void main(String[] args) {
        String balance = "Balance Trimestral Q3 2026\n"
                + "Ventas;1500000\n"
                + "Servicios;420000\n"
                + "Costo de mercadería;-800000\n"
                + "Sueldos;-450000\n"
                + "Alquileres;-120000\n"
                + "Impuestos;-95000";

        MotorReportes motor = new MotorReportes();
        motor.registrar(new ExportadorPDF());
        motor.registrar(new ExportadorExcel());
        motor.registrar(new ExportadorHTML());

        System.out.println("=== EXPORTACIÓN DEL BALANCE ===\n");
        motor.exportarTodos(balance);

        System.out.println("\n=== EXPORTACIÓN DE UN REPORTE INVÁLIDO ===\n");
        motor.exportarTodos("Reporte sin datos"); // solo título, sin filas
    }
}