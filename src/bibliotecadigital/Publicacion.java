package bibliotecadigital;

public abstract class Publicacion {
    private String titulo;
    private String autor;
    private int anio;
    private int totalPaginas;
    private int paginaActual;   // 0 = no empezado
    private boolean favorito;

    public Publicacion(String titulo, String autor, int anio, int totalPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.totalPaginas = Math.max(1, totalPaginas);
        this.paginaActual = 0;
        this.favorito = false;
    }

    // --- Comportamiento común ---
    public void avanzarPaginas(int n) {
        if (n > 0) {
            paginaActual = Math.min(totalPaginas, paginaActual + n);
        }
    }

    public void retrocederPaginas(int n) {
        if (n > 0) {
            paginaActual = Math.max(0, paginaActual - n);
        }
    }

    public void marcarFavorito(boolean valor) {
        this.favorito = valor;
    }

    public double porcentajeLeido() {
        return (paginaActual * 100.0) / totalPaginas; // evita división entera
    }

    // Cada subclase debe indicar su tipo
    public abstract String tipo();

    @Override
    public String toString() {
        return String.format("[%s] '%s' de %s (%d) — %d/%d páginas (%.1f%%)%s",
                tipo(), titulo, autor, anio, paginaActual, totalPaginas, porcentajeLeido(),
                favorito ? " ★" : "");
    }

    // equals/hashCode por titulo+autor+anio y misma clase
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Publicacion p = (Publicacion) o;
        return anio == p.anio
                && titulo.equalsIgnoreCase(p.titulo)
                && autor.equalsIgnoreCase(p.autor);
    }

    @Override
    public int hashCode() {
        int r = 17;
        r = 31 * r + titulo.toLowerCase().hashCode();
        r = 31 * r + autor.toLowerCase().hashCode();
        r = 31 * r + anio;
        return r;
    }

    // --- Getters/Setters ---
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public int getTotalPaginas() { return totalPaginas; }
    public void setTotalPaginas(int totalPaginas) { this.totalPaginas = Math.max(1, totalPaginas); }
    public int getPaginaActual() { return paginaActual; }
    public void setPaginaActual(int paginaActual) {
        if (paginaActual < 0) paginaActual = 0;
        if (paginaActual > totalPaginas) paginaActual = totalPaginas;
        this.paginaActual = paginaActual;
    }
    public boolean isFavorito() { return favorito; }
}
