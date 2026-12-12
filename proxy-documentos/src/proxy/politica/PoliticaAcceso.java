package proxy.politica;

import proxy.modelo.Rol;
import proxy.modelo.Usuario;

/** Regla de acceso centralizada: el rol del usuario debe alcanzar el nivel mínimo requerido. */
public class PoliticaAcceso {
    private final Rol rolMinimo;

    public PoliticaAcceso(Rol rolMinimo) {
        this.rolMinimo = rolMinimo;
    }

    public boolean permite(Usuario usuario) {
        return usuario.getRol().getNivel() >= rolMinimo.getNivel();
    }

    public Rol getRolMinimo() {
        return rolMinimo;
    }
}
