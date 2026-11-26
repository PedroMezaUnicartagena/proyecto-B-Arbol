import java.io.Serializable;

/**
 * Nodo de un árbol binario de expresión. Guarda un dato que puede ser
 * un operador ("+", "-", "*", "/") o un operando (un número, como
 * String, ej. "4" o "3.5"), y referencias a los hijos izquierdo y
 * derecho.
 *
 * Un nodo es una hoja (operando) cuando no tiene hijos.
 *
 * Se entrega completa.
 */
public class NodoArbol implements Serializable {
    private static final long serialVersionUID = 1L;

    private String dato;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(String dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public String getDato() { return dato; }
    public NodoArbol getIzquierdo() { return izquierdo; }
    public NodoArbol getDerecho() { return derecho; }
    public void setIzquierdo(NodoArbol izquierdo) { this.izquierdo = izquierdo; }
    public void setDerecho(NodoArbol derecho) { this.derecho = derecho; }

    public boolean esHoja() { return izquierdo == null && derecho == null; }

    public boolean esOperador() {
        return dato.equals("+") || dato.equals("-") || dato.equals("*") || dato.equals("/");
    }

    @Override
    public String toString() { return dato; }
}
