import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Interpreta el texto del reporte una sola vez para todos los exportadores
public class Reporte {
    private static final Locale LOCALE_AR = Locale.forLanguageTag("es-AR");

    public static class Fila {
        private final String concepto;
        private final double monto;

        public Fila(String concepto, double monto) {
            this.concepto = concepto;
            this.monto = monto;
        }

        public String getConcepto() { return concepto; }
        public double getMonto() { return monto; }
    }

    private final String titulo;
    private final List<Fila> filas;

    private Reporte(String titulo, List<Fila> filas) {
        this.titulo = titulo;
        this.filas = filas;
    }

    public static Reporte desde(String contenido) {
        if (contenido == null || contenido.isBlank()) {
            throw new IllegalArgumentException("El contenido del reporte está vacío.");
        }
        String[] lineas = contenido.split("\n");
        String titulo = lineas[0].trim();
        List<Fila> filas = new ArrayList<>();
        for (int i = 1; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty()) continue;
            String[] partes = linea.split(";");
            if (partes.length != 2) {
                throw new IllegalArgumentException("Fila inválida: \"" + linea + "\".");
            }
            try {
                filas.add(new Fila(partes[0].trim(), Double.parseDouble(partes[1].trim())));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Monto inválido en la fila: \"" + linea + "\".");
            }
        }
        if (filas.isEmpty()) {
            throw new IllegalArgumentException("El reporte no tiene filas de datos.");
        }
        return new Reporte(titulo, filas);
    }

    public String getTitulo() { return titulo; }
    public List<Fila> getFilas() { return filas; }

    // Ingresos positivos y egresos negativos: la suma es el resultado neto
    public double getTotal() {
        double total = 0;
        for (Fila f : filas) total += f.getMonto();
        return total;
    }

    // Formato argentino fijo: 1.500.000,00
    public static String formatearMonto(double monto) {
        return String.format(LOCALE_AR, "%,.2f", monto);
    }
}