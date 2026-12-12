package proxy.app;

import proxy.modelo.Rol;
import proxy.modelo.Usuario;
import proxy.politica.PoliticaAcceso;
import proxy.servicio.Documento;
import proxy.servicio.DocumentoProxy;

/** Cliente: depende únicamente de la interfaz Documento. */
public class Principal {

    public static void main(String[] args) {
        DocumentoProxy proxy = new DocumentoProxy(
                "Reglamento académico 2026", new PoliticaAcceso(Rol.DOCENTE));
        Documento documento = proxy;

        Usuario invitado = new Usuario("Luis", Rol.INVITADO);
        Usuario docente = new Usuario("Marta", Rol.DOCENTE);
        Usuario administrador = new Usuario("Carlos", Rol.ADMINISTRADOR);

        System.out.println("=== Documento creado a través del proxy ===");
        System.out.println("¿Documento real cargado? " + proxy.estaCargado());

        solicitar(documento, invitado, "1. Solicitud DENEGADA (no se debe cargar el recurso)");
        System.out.println("¿Documento real cargado? " + proxy.estaCargado());

        solicitar(documento, docente, "2. Solicitud PERMITIDA (carga diferida)");
        System.out.println("¿Documento real cargado? " + proxy.estaCargado());

        solicitar(documento, administrador, "3. Solicitud PERMITIDA (reutiliza el recurso)");
    }

    private static void solicitar(Documento documento, Usuario usuario, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        System.out.println("   " + usuario.getNombre() + " solicita leer el documento.");
        String resultado = documento.leer(usuario);
        System.out.println("   Resultado: " + (resultado != null ? resultado : "sin acceso"));
    }
}
