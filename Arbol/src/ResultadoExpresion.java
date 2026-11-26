import java.io.Serializable;

/**
 * Contenedor de todos los resultados producidos al procesar una
 * expresión: su forma postfija, los tres recorridos, el resultado
 * numérico, y la raíz del árbol construido (para poder dibujarlo).
 *
 * Se entrega completa: la produce el método ya resuelto
 * {@code ArbolExpresion.procesarExpresion(String)}, que internamente
 * llama a los métodos TODO que el estudiante debe completar.
 */
public class ResultadoExpresion implements Serializable {
    private static final long serialVersionUID = 1L;

    public String expresionOriginal;
    public String expresionPostfija;
    public String prefijo;
    public String infijoConParentesis;
    public String postfijo;
    public double resultado;
    public transient NodoArbol raiz; // no se serializa: solo se usa para dibujar en pantalla

    @Override
    public String toString() {
        return "Expresion: " + expresionOriginal
                + "\nPostfija:  " + expresionPostfija
                + "\nPrefijo:   " + prefijo
                + "\nInfijo:    " + infijoConParentesis
                + "\nPostorden: " + postfijo
                + "\nResultado: " + resultado;
    }
}
