import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/****************************************************************************
 * Palabra de honor:
 * - No he discutido ni mostrado el código de mi programa con alguien que no sea mi
 *   compañero de CIPA, Profesor o con el monitor asignado a este curso.
 * - No he utilizado código obtenido de otro u otros estudiantes,
 *   o cualquier otra fuente no autorizada, ya sea modificado o sin modificar.
 * - Si llego a hacer uso de código de IA Generativa, debo indicar con exactitud
 *   qué análisis del código realicé.
 * - Si cualquier código o documentación utilizada en mi programa no es de mi autoría,
 *   debo señalarlo claramente con una cita apropiada en los comentarios de mi programa.
 * - No copio y pego código de IA generativa sin analizarlo.
 *
 * <Pedro Alfonso Meza Gonzalez – 7502420034> (integrante 1)
 * <Ivan Dario Puerta Alvarez – 7502420022> (integrante 2)
 * <Steven David Mestra Mendoza - 7502623003> (integrante 3)
 * <Maria Camila Lopez Villa - > (integrante 4)
 *
 ****************************************************************************/

import java.nio.charset.StandardCharsets;

/**
 * TAD Árbol binario de expresión para el Motor de Evaluación de Fórmulas.
 *
 * CÓDIGO BASE — Proyecto de Fin de Curso (Opción B: Árbol de Expresión).
 *
 * Debes completar los métodos marcados con // TODO. No modifiques las
 * firmas de los métodos, los atributos, ni los métodos ya resueltos.
 *
 * No se permite usar ninguna colección de java.util. Todas las
 * estructuras necesarias (Pila<T>, NodoArbol) ya están construidas:
 * Pila<T> se reutiliza tal cual de la actividad de Digiturno.
 *
 * Para verificar tu trabajo sin abrir la interfaz gráfica, ejecuta la
 * clase Pruebas (Pruebas.java), que contiene una serie de casos con su
 * resultado esperado. Para probarlo con la interfaz gráfica completa,
 * ejecuta la clase VentanaPrincipal (Main).
 */
public class ArbolExpresion {

    private NodoArbol raiz;
    private Lista<RegistroExpresion> historial;

    public ArbolExpresion() {
        raiz = null;
        historial = new Lista<>();
    }

    // ----------------------------------------------------------------
    // Métodos de apoyo YA RESUELTOS (no son TODO, no los modifiques).
    // ----------------------------------------------------------------

    public NodoArbol getRaiz() { return raiz; }

    public void agregarRegistroAlHistorial(RegistroExpresion r) { historial.agregar(r); }

    public Lista<RegistroExpresion> getHistorial() { return historial; }

    /**
     * Método ya resuelto que orquesta todo el pipeline: convierte la
     * expresión a postfija, construye el árbol, genera los tres
     * recorridos y evalúa el resultado. Internamente llama a los
     * métodos TODO 1 a 6 que debes completar más abajo. No necesitas
     * (ni debes) modificar este método.
     */
    public ResultadoExpresion procesarExpresion(String infija) {
        String postfija = convertirAPostfija(infija);
        NodoArbol raizArbol = construirArbol(postfija);
        this.raiz = raizArbol;

        ResultadoExpresion r = new ResultadoExpresion();
        r.expresionOriginal = infija;
        r.expresionPostfija = postfija;
        r.raiz = raizArbol;
        r.prefijo = recorridoPreorden(raizArbol);
        r.infijoConParentesis = recorridoInorden(raizArbol);
        r.postfijo = recorridoPostorden(raizArbol);
        r.resultado = evaluar(raizArbol);
        return r;
    }

    /** Precedencia de un operador: 2 para * y /, 1 para + y -, 0 para cualquier otro carácter. */
    private int precedencia(char operador) {
        if (operador == '+' || operador == '-') return 1;
        if (operador == '*' || operador == '/') return 2;
        return 0;
    }

    private boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private boolean esOperadorToken(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    // ----------------------------------------------------------------
    // TODO 1: convertirAPostfija
    // ----------------------------------------------------------------
    /*
     * TODO 1 - Convertir una expresión infija con paréntesis a su
     * forma postfija (algoritmo shunting-yard simplificado).
     *
     * Debes recorrer la expresión carácter por carácter, manteniendo:
     *  - Un StringBuilder "salida" con el resultado postfijo que vas
     *    construyendo (separa cada token con un espacio: por ejemplo
     *    "3 4 +", no "34+").
     *  - Una Pila<Character> con los operadores y paréntesis pendientes.
     *  - Un StringBuilder "numeroActual" para ir acumulando los
     *    dígitos (y el punto decimal) de un número que puede tener
     *    más de un carácter (ej. "12" o "3.5").
     *
     * Reglas, para cada carácter c de la expresión:
     *  1) Si c es un espacio en blanco, ignóralo (continúa con el
     *     siguiente carácter).
     *  2) Si c es un dígito o un punto, agrégalo a "numeroActual" y
     *     continúa con el siguiente carácter (el número puede seguir
     *     creciendo en la próxima vuelta).
     *  3) Si llegaste hasta aquí y "numeroActual" tiene contenido,
     *     significa que el número ya terminó: agrégalo a "salida"
     *     (seguido de un espacio) y vacía "numeroActual".
     *  4) Si c es '(', apílalo tal cual.
     *  5) Si c es ')', desapila y agrega a "salida" (con espacio)
     *     todo lo que haya en el tope de la pila HASTA encontrar un
     *     '(' (ese '(' se descarta, no se agrega a la salida).
     *  6) Si c es un operador (usa esOperador(c)): mientras el tope de
     *     la pila no sea '(' y tenga precedencia mayor o igual a la de
     *     c, desapílalo y agrégalo a "salida"; luego apila c.
     *  7) Al terminar de recorrer toda la expresión: si quedó un
     *     número pendiente en "numeroActual", agrégalo a la salida;
     *     luego desapila y agrega a la salida todo lo que quede en la
     *     pila.
     *  8) Retorna salida.toString().trim() (el trim() quita el espacio
     *     final sobrante).
     *
     * @param infija la expresión con paréntesis digitada por el usuario.
     * @return la expresión equivalente en notación postfija, con tokens separados por un espacio.
     */

    /**
     * Convierte una expresion infija en postfija
     * @param infija expresion
     * @return retorna la expresion postfija
     */
    public String convertirAPostfija(String infija) {
        StringBuilder salida = new StringBuilder();
        Pila<Character> pendientes = new Pila<Character>();
        StringBuilder numeroActual = new StringBuilder();

        for (int i =0;i<infija.length();i++){
            Character c = infija.charAt(i);
            if (Character.isWhitespace(c)){
                continue;
            }
            if(Character.isDigit(c) || c == '.'){
                numeroActual.append(c);
                continue;
            }
            if (!numeroActual.isEmpty()){
                salida.append(numeroActual+" ");
                numeroActual.setLength(0);
            }

            if (c == '(') {
                pendientes.apilar(c);
            } else if ( c == ')' ) {
                while (!pendientes.estaVacia()){
                    Character desapilado = pendientes.desapilar();
                    if(desapilado!='('){
                        salida.append(desapilado+" ");
                    }
                }
            } else if (esOperador(c)) {
                while (!pendientes.estaVacia() && pendientes.verTope() != '(' && precedencia(pendientes.verTope()) >= precedencia(c)){
                    salida.append(pendientes.desapilar()+ ' ');

                }
                pendientes.apilar(c);            }
        }

        if (!numeroActual.isEmpty()){
            salida.append(numeroActual+" ");
            numeroActual.setLength(0);
        }

        while (!pendientes.estaVacia()){
            salida.append(pendientes.desapilar()+ " ");
        }

        return salida.toString().trim();
    }

    // ----------------------------------------------------------------
    // TODO 2: construirArbol
    // ----------------------------------------------------------------
    /*
     * TODO 2 - Construir el árbol binario de expresión a partir de la
     * expresión ya convertida a postfija.
     *
     * Debes:
     *  1) Separar la expresión postfija en tokens (usa
     *     postfija.split("\\s+") para partir por espacios).
     *  2) Crear una Pila<NodoArbol> vacía.
     *  3) Para cada token, en orden:
     *     - Si el token es un operador (usa esOperadorToken(token)):
     *       desapila DOS nodos de la pila (el primero que sacas es el
     *       hijo DERECHO, el segundo que sacas es el hijo IZQUIERDO —
     *       el orden importa, ya que la resta y la división no son
     *       conmutativas); crea un new NodoArbol(token), asígnale esos
     *       dos hijos, y apílalo de vuelta.
     *     - Si el token es un operando (un número): crea un
     *       new NodoArbol(token) (sin hijos, es una hoja) y apílalo.
     *  4) Al terminar de procesar todos los tokens, la pila debe
     *     contener un único nodo: la raíz del árbol completo.
     *     Desapílalo y retórnalo (si la pila queda vacía o la
     *     expresión de entrada era vacía, retorna null).
     *
     * @param postfija la expresión en notación postfija, con tokens separados por un espacio.
     * @return la raíz del árbol de expresión construido.
     */

    /**
     * Metodo que construye el arbol toma como base la expresion postfija la convierte a tokens
     * y retorna el arbol construido
     * @param postfija expresion postfija a ser convertida
     * @return retorna el arbol
     */
    public NodoArbol construirArbol(String postfija) {
        if (postfija==null || postfija.trim().isEmpty()) {
            return null;
        }

        String[] tokens = postfija.trim().split("\\s+");
        Pila<NodoArbol> nodos = new Pila<NodoArbol>();

        for(String token : tokens){
            if(esOperadorToken(token)){
                NodoArbol hijoDerecho = nodos.desapilar();
                NodoArbol hijoIzquierdo = nodos.desapilar();
                NodoArbol miNodo = new NodoArbol(token);
                miNodo.setDerecho(hijoDerecho);
                miNodo.setIzquierdo(hijoIzquierdo);
                nodos.apilar(miNodo);
            } else if (!esOperadorToken(token)) {
                NodoArbol hoja = new NodoArbol(token);
                nodos.apilar(hoja);
            }
        }

        if(!nodos.estaVacia()){
            return nodos.desapilar();
        }
        return null;
    }

    // ----------------------------------------------------------------
    // TODO 3: recorridoPreorden
    // ----------------------------------------------------------------
    /*
     * TODO 3 - Recorrido en preorden (prefijo): procesar el nodo,
     * luego el hijo izquierdo, luego el hijo derecho.
     *
     * Debe ser un método RECURSIVO:
     *  1) Caso base: si nodo es null, retorna "" (cadena vacía).
     *  2) Caso recursivo: construye el resultado como el dato del
     *     nodo, seguido (si no está vacío) del resultado recursivo
     *     sobre el hijo izquierdo, seguido (si no está vacío) del
     *     result=3 4 +ado recursivo sobre el hijo derecho — separando cada
     *     parte con un espacio.
     *
     * Ejemplo: para el árbol de "3 4 +", el resultado debe ser "+ 3 4".
     *
     * @param nodo la raíz del (sub)árbol a recorrer.
     * @return la representación en preorden de ese (sub)árbol.
     */

    /**
     * Metodo que devuelve el recorrido en preorden de un arbol usando recursividad
     *
     * @param nodo el arbol que se le sacará el recorrido
     * @return la string que representa el recorrido preorden
     */
    public String recorridoPreorden(NodoArbol nodo) {
        if (nodo == null){
            return "";
        }
        StringBuilder resultado = new StringBuilder();
        resultado.append(nodo.getDato()+" ");

        if(!recorridoPreorden(nodo.getIzquierdo()).isEmpty()){
            resultado.append(recorridoPreorden(nodo.getIzquierdo())+" ");
        }
        if(!recorridoPreorden(nodo.getDerecho()).isEmpty()){
            resultado.append(recorridoPreorden(nodo.getDerecho())+ " ");
        }

        return resultado.toString().trim();
    }

    // ----------------------------------------------------------------
    // TODO 4: recorridoInorden
    // ----------------------------------------------------------------
    /*
     * TODO 4 - Recorrido en inorden (infijo), agregando paréntesis
     * para que el resultado sea una expresión válida y sin ambigüedad.
     *
     * Debe ser un método RECURSIVO:
     *  1) Caso base: si nodo es null, retorna "".
     *  2) Si el nodo es una hoja (nodo.esHoja()), retorna simplemente
     *     su dato (un operando no necesita paréntesis).
     *  3) Si el nodo es un operador: construye el resultado como
     *     "(" + recorrido inorden del hijo izquierdo + " " + el dato
     *     del nodo + " " + recorrido inorden del hijo derecho + ")".
     *     Es decir: abre paréntesis ANTES de la primera llamada
     *     recursiva (al hijo izquierdo) y cierra paréntesis DESPUÉS de
     *     la segunda llamada recursiva (al hijo derecho).
     *
     * Ejemplo: para el árbol de "4 5 + 3 1 - *", el resultado debe
     * ser "((4 + 5) * (3 - 1))".
     *
     * @param nodo la raíz del (sub)árbol a recorrer.
     * @return la representación en infijo (con paréntesis) de ese (sub)árbol.
     */

    /**
     * Metodo que devuelve el recorrido inorden usando recursividad
     * @param nodo arbol que se le hara el recorrido
     * @return string con el recorrido inorden
     */
    public String recorridoInorden(NodoArbol nodo) {
        if(nodo == null){
            return "";
        }
        if (nodo.esHoja()){
            return nodo.getDato();
        }
        if (nodo.esOperador()){
            StringBuilder resultado = new StringBuilder();
            resultado.append("(" + recorridoInorden(nodo.getIzquierdo()) + " " + nodo.getDato()
                    + " " + recorridoInorden(nodo.getDerecho()) + ")");
            return resultado.toString().trim();
        }

        return "";
    }

    // ----------------------------------------------------------------
    // TODO 5: recorridoPostorden
    // ----------------------------------------------------------------
    /**
     * TODO 5 - Recorrido en postorden (postfijo): procesar el hijo
     * izquierdo, luego el hijo derecho, luego el nodo.
     *
     * Debe ser un método RECURSIVO, análogo al preorden (TODO 3) pero
     * ubicando el dato del nodo AL FINAL en vez de al principio.
     *
     * Ejemplo: para el árbol de "3 4 +", el resultado debe ser "3 4 +"
     * (debe coincidir exactamente con la expresión postfija original:
     * es una buena forma de autoverificar tu propio trabajo).
     *
     * @param nodo la raíz del (sub)árbol a recorrer.
     * @return la representación en postorden de ese (sub)árbol.
     */
    /**
     * metodo que devuelve el recorrido postorden usando recursividad
     * @param nodo arbol que se le hara el recorrido
     * @return el string con el recorrido postorden
     */
    public String recorridoPostorden(NodoArbol nodo) {
        if(nodo == null){
            return "";
        }
        if (nodo.esHoja()){
            return nodo.getDato();
        }
        if (nodo.esOperador()){
            StringBuilder resultado = new StringBuilder();
            resultado.append(recorridoPostorden(nodo.getIzquierdo()) + " " + recorridoPostorden(nodo.getDerecho())
                    + " " + nodo.getDato());
            return resultado.toString().trim();
        }

        return "";
    }

    // ----------------------------------------------------------------
    // TODO 6: evaluar
    // ----------------------------------------------------------------
    /*
     * TODO 6 - Evaluar recursivamente el árbol y calcular su resultado
     * numérico.
     *
     * Debe ser un método RECURSIVO:
     *  1) Caso base: si nodo es null, retorna 0.0.
     *  2) Si el nodo es una hoja (nodo.esHoja()), retorna
     *     Double.parseDouble(nodo.getDato()) (el operando convertido a número).
     *  3) Si el nodo es un operador: evalúa recursivamente el hijo
     *     izquierdo y el hijo derecho, y aplica la operación
     *     correspondiente sobre esos dos resultados (+, -, *, /).
     *     Puedes usar un switch sobre nodo.getDato().
     *
     * @param nodo la raíz del (sub)árbol a evaluar.
     * @return el valor numérico de esa (sub)expresión.
     */

    /**
     * metodo que retorna el resultado de una expresion evaluandula recursivamente
     * @param nodo arbol que se va a evaluar
     * @return retorna el resultado de la expresion evaluada
     */
    public double evaluar(NodoArbol nodo) {
        if (nodo == null){
            return 0.0;
        }
        if(nodo.esHoja()){
            return Double.parseDouble(nodo.getDato());
        }
        if(nodo.esOperador()){
            switch (nodo.getDato()) {
                case "+": return evaluar(nodo.getIzquierdo()) + evaluar(nodo.getDerecho());
                case "-": return evaluar(nodo.getIzquierdo()) - evaluar(nodo.getDerecho());
                case "*": return evaluar(nodo.getIzquierdo()) * evaluar(nodo.getDerecho());
                case "/": return evaluar(nodo.getIzquierdo()) / evaluar(nodo.getDerecho());
            }
        }
        return 0.0;
    }

    // ----------------------------------------------------------------
    // TODO 7: cargarFormulasDesdeJSON
    // ----------------------------------------------------------------
    /**
     * TODO 7 - Evaluar automáticamente las expresiones de prueba leídas
     * desde el archivo JSON (ver LectorFormulasJSON, clase ya resuelta).
     *
     * Debes:
     *  1) Recorrer el arreglo "expresiones" con un for-each.
     *  2) Para cada expresión, llamar a procesarExpresion(expresion)
     *     (método ya resuelto que ejecuta todo el pipeline: TODO 1 a 6).
     *  3) Imprimir el resultado obtenido (puedes usar System.out.println
     *     directamente sobre el ResultadoExpresion, ya que su toString()
     *     ya está resuelto).
     *
     * @param expresiones las expresiones de prueba ya leídas del JSON.
     */
    /**
     * carga las formulas las procesa y imprime
     * @param expresiones array de expreciones a procesar
     */
    public void cargarFormulasDesdeJSON(String[] expresiones) {
    for (String expresion : expresiones){
        System.out.println(procesarExpresion(expresion));
    }

    }

    // ----------------------------------------------------------------
    // TODO 8: guardarHistorialBinario
    // ----------------------------------------------------------------
    /*
     * TODO 8 - Persistencia (escritura binaria) del historial de
     * expresiones evaluadas por el usuario.
     *
     * Debes:
     *  1) Verificar que exista la carpeta "datos"; si no, crearla
     *     (usa java.io.File y el método mkdirs()).
     *  2) Abrir un ObjectOutputStream sobre un FileOutputStream que
     *     apunte a "datos/historial_expresiones.dat" (usa try-with-resources).
     *  3) Escribir el objeto "historial" completo con
     *     oos.writeObject(historial).
     *  4) Imprimir un mensaje confirmando cuántos registros se
     *     guardaron (historial.tamano()).
     *  5) Capturar IOException e imprimir un mensaje de error si algo falla.
     */
    /**
     * Metodo que guarda el historial en formato binario
     */
    public void guardarHistorialBinario() {
        File carpeta = new File("datos");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (ObjectOutputStream stream = new ObjectOutputStream(
                new FileOutputStream("datos/historial_expresiones.dat"))) {
            stream.writeObject(historial);
            System.out.println("Se guardaron satisfactoriamente " +historial.tamano()+ " registros");
        } catch (IOException e) {
            System.out.println("Hubo un error " + e.getMessage());
        }
    }
}
