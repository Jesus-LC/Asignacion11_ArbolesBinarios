
package implementaciones;

import excepciones.ExcepcionesArbol;
import interfaces.ITree;

public class ArbolBinario<T> implements ITree<T> {
    protected NodoArbol<T> raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public ArbolBinario(T datoRaiz) {
        raiz = new NodoArbol<>(datoRaiz);
    }

    public ArbolBinario(T datoRaiz, ArbolBinario<T> izq, ArbolBinario<T> der) {
        raiz = new NodoArbol<>(datoRaiz);
        if (izq != null && !izq.empty()) raiz.hijoIzq = izq.raiz;
        if (der != null && !der.empty()) raiz.hijoDer = der.raiz;
    }

    @Override
    public T getRootData() {
        if (empty()) throw new ExcepcionesArbol("Árbol vacío");
        return raiz.dato;
    }

    @Override
    public int getHeight() {
        return getHeight(raiz);
    }

    private int getHeight(NodoArbol<T> nodo) {
        if (nodo == null) return 0;
        return 1 + Math.max(getHeight(nodo.hijoIzq), getHeight(nodo.hijoDer));
    }

    @Override
    public int getNumberNodes() {
        return getNumberNodes(raiz);
    }

    private int getNumberNodes(NodoArbol<T> nodo) {
        if (nodo == null) return 0;
        return 1 + getNumberNodes(nodo.hijoIzq) + getNumberNodes(nodo.hijoDer);
    }

    @Override
    public boolean empty() {
        return raiz == null;
    }

    @Override
    public void clear() {
        raiz = null;
    }

    @Override
    public boolean contains(T dato) {
        return contains(raiz, dato);
    }

    private boolean contains(NodoArbol<T> nodo, T dato) {
        if (nodo == null) return false;
        if (nodo.dato.equals(dato)) return true;
        return contains(nodo.hijoIzq, dato) || contains(nodo.hijoDer, dato);
    }
}
