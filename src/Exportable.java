public interface Exportable {
    // Cada formato transforma el mismo contenido a su manera
    void exportar(String contenidoReporte);

    String getFormato();

    String getExtension();
}