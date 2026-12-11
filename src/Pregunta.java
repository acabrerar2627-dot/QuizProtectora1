public class Pregunta {

    //Atributos
    private String enunciado;
    private String categoria;
    private Respuesta[] respuestas;

    //Constructor
    public Pregunta(String enunciado, String categoria, Respuesta[] respuestas) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.respuestas = respuestas;
    }

    //Getters
    public String getEnunciado() {
        return enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public Respuesta[] getRespuestas() {
        return respuestas;
    }

    public boolean comprobarRespuesta(char etiqueta) {
        for (Respuesta r : respuestas) {
            if (r.getEtiqueta() == etiqueta) {
                return r.esCorrecta();
            }
        }
        return false;
    }

    public String obtenerRespuestaCorrecta() {
        for (Respuesta r : respuestas) {
            if (r.esCorrecta()) {
                return r.getTexto();
            }
        }
        return null;
    }

}

