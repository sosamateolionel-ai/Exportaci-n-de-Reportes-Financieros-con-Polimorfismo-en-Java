public class ExportadorHTML implements Exportable {

    @Override
    public String getFormato() { return "HTML"; }

    @Override
    public String getExtension() { return "html"; }

    @Override
    public void exportar(String contenidoReporte) {
        Reporte reporte = Reporte.desde(contenidoReporte);
        String titulo = escapar(reporte.getTitulo());

        System.out.println("[HTML] Generando reporte_financiero.html");
        System.out.println("[HTML] <!DOCTYPE html>");
        System.out.println("[HTML] <html lang=\"es\"><head><meta charset=\"UTF-8\"><title>" + titulo + "</title>");
        System.out.println("[HTML] <style>table{border-collapse:collapse}td.pos{color:#060}"
                + "td.neg{color:#c00}tr.total{font-weight:bold}</style></head>");
        System.out.println("[HTML] <body><h1>" + titulo + "</h1>");
        System.out.println("[HTML] <table>");
        System.out.println("[HTML]   <tr><th>Concepto</th><th>Monto</th></tr>");
        for (Reporte.Fila f : reporte.getFilas()) {
            System.out.println("[HTML]   <tr><td>" + escapar(f.getConcepto()) + "</td>" + celdaMonto(f.getMonto()) + "</tr>");
        }
        System.out.println("[HTML]   <tr class=\"total\"><td>RESULTADO NETO</td>" + celdaMonto(reporte.getTotal()) + "</tr>");
        System.out.println("[HTML] </table></body></html>");
    }

    private String celdaMonto(double monto) {
        String clase = monto < 0 ? "neg" : "pos";
        String texto = (monto < 0 ? "-$" : "$") + Reporte.formatearMonto(Math.abs(monto));
        return "<td class=\"" + clase + "\">" + texto + "</td>";
    }

    // Evita que un concepto con símbolos rompa el marcado
    private String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}