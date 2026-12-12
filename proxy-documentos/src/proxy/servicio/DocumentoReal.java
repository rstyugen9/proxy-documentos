package proxy.servicio;

import proxy.modelo.Usuario;

/**
 * Objeto real (RealSubject). Su creación es costosa: simula la carga
 * de un archivo pesado desde disco o red.
 */
public class DocumentoReal implements Documento {
    private final String titulo;
    private final String contenido;

    public DocumentoReal(String titulo) {
        this.titulo = titulo;
        System.out.println("   [DocumentoReal] Cargando '" + titulo + "' (operación costosa)...");
        simularCargaPesada();
        this.contenido = "Contenido confidencial del documento '" + titulo + "'.";
        System.out.println("   [DocumentoReal] Carga terminada.");
    }

    private void simularCargaPesada() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String leer(Usuario usuario) {
        return contenido;
    }
}
