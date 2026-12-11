public class Respuesta {

    //Atributos
    private char etiqueta;
    private String texto;
    private boolean correcta;

    //Constructor
    public Respuesta(char etiqueta, String texto, boolean correcta) {
        this.etiqueta = etiqueta;
        this.texto = texto;
        this.correcta = correcta;
    }
    //Getters
    public char getEtiqueta() {
        return etiqueta;
    }

    public String getTexto() {
        return texto;
    }
    public boolean esCorrecta() {
        return correcta;
    }
}
