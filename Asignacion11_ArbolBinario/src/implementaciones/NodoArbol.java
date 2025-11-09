
package implementaciones;

public class NodoArbol<T> {
    T dato;
    NodoArbol<T> hijoIzq;
    NodoArbol<T> hijoDer;

    public NodoArbol(T dato) {
        this.dato = dato;
    }
}
