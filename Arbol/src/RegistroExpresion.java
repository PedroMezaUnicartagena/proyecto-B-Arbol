import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Registro histórico de una expresión evaluada por el usuario.
 * Se guarda en el archivo binario de historial.
 *
 * Se entrega completa.
 */
public class RegistroExpresion implements Serializable {
    private static final long serialVersionUID = 1L;

    private String expresionOriginal;
    private String expresionPostfija;
    private double resultado;
    private String fechaHora;

    public RegistroExpresion(String expresionOriginal, String expresionPostfija, double resultado) {
        this.expresionOriginal = expresionOriginal;
        this.expresionPostfija = expresionPostfija;
        this.resultado = resultado;
        this.fechaHora = LocalDateTime.now().toString();
    }

    @Override
    public String toString() {
        return fechaHora + " | " + expresionOriginal + " = " + resultado
                + " (postfija: " + expresionPostfija + ")";
    }
}
