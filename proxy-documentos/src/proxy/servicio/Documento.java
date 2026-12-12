package proxy.servicio;

import proxy.modelo.Usuario;

/**
 * Interfaz común (Subject). El cliente solo depende de este contrato,
 * sin saber si habla con el proxy o con el documento real.
 */
public interface Documento {
    String leer(Usuario usuario);
}
