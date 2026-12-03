import java.util.Locale;

public class ExportadorExcel implements Exportable {

    @Override
    public String getFormato() { return "EXCEL"; }

    @Override
    public String getExtension() { return "xlsx"; }

    @Override
    public void exportar(String contenidoReporte) {
        Reporte reporte = Reporte.desde(contenidoReporte);

        System.out.println("[EXCEL] Creando libro reporte_financiero.xlsx");
        System.out.println("[EXCEL] Hoja \"Reporte\" | Estilos: encabezados en negrita, formato numérico #,##0.00");
        System.out.println("[EXCEL] A1:B1 (combinadas) = \"" + reporte.getTitulo() + "\"");
        System.out.println("[EXCEL] A2 = \"Concepto\" | B2 = \"Monto\"");

        int fila = 3; // los datos empiezan en la fila 3
        for (Reporte.Fila f : reporte.getFilas()) {
            System.out.println("[EXCEL] A" + fila + " = \"" + f.getConcepto() + "\" | B" + fila +
                    " = " + numero(f.getMonto()));
            fila++;
        }

        int primera = 3;
        int ultima = fila - 1;
        System.out.println("[EXCEL] A" + fila + " = \"RESULTADO NETO\" | B" + fila +
                " = fórmula SUM(B" + primera + ":B" + ultima + ") -> " + numero(reporte.getTotal()));
        System.out.println("[EXCEL] Libro guardado: " + fila + " filas x 2 columnas.");
    }

    // En una planilla el valor es numérico, no texto con separadores
    private String numero(double valor) {
        return String.format(Locale.ROOT, "%.2f", valor);
    }
}