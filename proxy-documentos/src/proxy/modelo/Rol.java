package proxy.modelo;

/** Roles que determinan qué nivel de documento puede consultar un usuario. */
public enum Rol {
    INVITADO(0),
    ESTUDIANTE(1),
    DOCENTE(2),
    ADMINISTRADOR(3);

    private final int nivel;

    Rol(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}
