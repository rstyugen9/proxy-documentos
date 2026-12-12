package proxy.servicio;

import proxy.modelo.Usuario;
import proxy.politica.PoliticaAcceso;

/**
 * Proxy de protección y de carga diferida (virtual).
 * 1) Verifica permisos antes de delegar.
 * 2) Crea el DocumentoReal solo cuando se autoriza y se necesita.
 * 3) Reutiliza la misma instancia en lecturas posteriores.
 */
public class DocumentoProxy implements Documento {
    private final String titulo;
    private final PoliticaAcceso politica;
    private DocumentoReal documentoReal; // null hasta la primera lectura autorizada

    public DocumentoProxy(String titulo, PoliticaAcceso politica) {
        this.titulo = titulo;
        this.politica = politica;
    }

    @Override
    public String leer(Usuario usuario) {
        if (!politica.permite(usuario)) {
            System.out.println("   [Proxy] ACCESO DENEGADO a " + usuario
                    + ": se requiere rol " + politica.getRolMinimo() + " o superior.");
            return null;
        }
        System.out.println("   [Proxy] Acceso autorizado a " + usuario + ".");
        if (documentoReal == null) {
            System.out.println("   [Proxy] Primera lectura autorizada: se crea el documento real.");
            documentoReal = new DocumentoReal(titulo);
        } else {
            System.out.println("   [Proxy] Se reutiliza el documento real ya cargado.");
        }
        return documentoReal.leer(usuario);
    }

    /** Solo para demostrar en la ejecución si el objeto real ya fue creado. */
    public boolean estaCargado() {
        return documentoReal != null;
    }
}
