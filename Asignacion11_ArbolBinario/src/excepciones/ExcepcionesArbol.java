
package excepciones;

public class ExcepcionesArbol extends RuntimeException {
    public ExcepcionesArbol() {
        super();
    }

    public ExcepcionesArbol(String mensaje) {
        super(mensaje);
    }
}
