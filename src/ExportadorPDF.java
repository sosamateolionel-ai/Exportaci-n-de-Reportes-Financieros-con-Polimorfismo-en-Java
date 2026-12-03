public class ExportadorPDF implements Exportable {

    @Override
    public String getFormato() { return "PDF"; }

    @Override
    public String getExtension() { return "pdf"; }

    @Override
    public void exportar(String contenidoReporte) {
        Reporte reporte = Reporte.desde(contenidoReporte);

        String borde = "+------------------------+----------------+";
        System.out.println("[PDF] Generando reporte_financiero.pdf");
        System.out.println("[PDF] Cabecera %PDF-1.7 | Fuente: Helvetica 12 pt | Márgenes: 2 cm");
        System.out.println("[PDF] Título (centrado, negrita): " + reporte.getTitulo());
        System.out.println("[PDF] " + borde);
        System.out.println(String.format("[PDF] | %-22s | %14s |", "Concepto", "Monto"));
        System.out.println("[PDF] " + borde);
        for (Reporte.Fila f : reporte.getFilas()) {
            System.out.println(String.format("[PDF] | %-22s | %14s |",
                    f.getConcepto(), Reporte.formatearMonto(f.getMonto())));
        }
        System.out.println("[PDF] " + borde);
        System.out.println(String.format("[PDF] | %-22s | %14s |",
                "RESULTADO NETO", Reporte.formatearMonto(reporte.getTotal())));
        System.out.println("[PDF] " + borde);
        System.out.println("[PDF] Pie: Página 1 de 1");
    }
}