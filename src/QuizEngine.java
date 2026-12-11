import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    //Constantes
    private static final int MIN_PREGUNTAS = 5;
    private static final int MAX_PREGUNTAS = 20;
    private static final String SEPARADOR = "----------------------------------------";
    private static final String MENSAJE_BAJO = "¡Sigue aprendiendo, tus mascotas te lo agradecerán!";
    private static final String MENSAJE_MEDIO = "¡Vas por buen camino, ya sabes lo básico!";
    private static final String MENSAJE_ALTO = "¡Muy bien! Casi eres un experto en mascotas.";
    private static final String MENSAJE_PERFECTO = "¡Perfecto! Eres un gran cuidador. ¡Adopta, no compres!";

    //Atributos
    private BancoPreguntas bancoPreguntas;
    private ArrayList<GameRecord> estadisticas;
    private String nombreUsuario;
    private int categoriaSeleccionada;
    private int numeroPreguntas;
    private int indicePregunta;
    private int aciertos;
    private int errores;
    private Pregunta[] preguntasSeleccionadas;


    //Constructor
    public QuizEngine(BancoPreguntas bancoPreguntas) {
        this.bancoPreguntas = bancoPreguntas;
        estadisticas = new ArrayList<>();
    }

    //Getter
    public ArrayList<GameRecord> getEstadisticas() {
        return estadisticas;
    }

    //Metodos
    public boolean validarCategoria(int categoria) {
        return categoria >= 0 && categoria < bancoPreguntas.getCategorias().length;
    }

    public boolean validarNumeroPreguntas(int cantidad, int categoria) {
        return cantidad >= MIN_PREGUNTAS && cantidad <= MAX_PREGUNTAS && cantidad <= bancoPreguntas.obtenerCantidadPreguntas(categoria);
    }

    public boolean validarRespuesta(String respuesta) {
        if (respuesta == null || respuesta.length() != 1) {
            return false;
        }
        char letra = Character.toUpperCase(respuesta.charAt(0));
        return letra == 'A' || letra == 'B' || letra == 'C';
    }

    public GameRecord iniciarPartida() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(SEPARADOR);
        System.out.println("Introducir nombre del usuario:");
        nombreUsuario = scanner.nextLine();

        int categoria;
        do {
            System.out.println(SEPARADOR);
            System.out.println("Elegir categoria");
            for (int i = 0; i < bancoPreguntas.getCategorias().length; i++) {
                System.out.println(i + " - " + bancoPreguntas.getCategorias()[i]);
            }
            categoria = Integer.parseInt(scanner.nextLine());

        } while (!validarCategoria(categoria));
        categoriaSeleccionada = categoria;

        int cantidad;
        do {
            System.out.println(SEPARADOR);
            System.out.println("¿Cuántas preguntas quieres? (entre " + MIN_PREGUNTAS + " y " + MAX_PREGUNTAS + ")");
            cantidad = Integer.parseInt(scanner.nextLine());
        } while (!validarNumeroPreguntas(cantidad, categoriaSeleccionada));
        numeroPreguntas = cantidad;

        preguntasSeleccionadas = bancoPreguntas.obtenerPreguntasAleatorias(categoriaSeleccionada, numeroPreguntas);
        indicePregunta = 0;
        aciertos = 0;
        errores = 0;

        while (!comprobarFinJuego()) {
            System.out.println(SEPARADOR);
            mostrarPregunta();
            String respuesta;
            do {
                respuesta = scanner.nextLine();
                if (!validarRespuesta(respuesta)) {
                    System.out.println("Error: solo se admite A, B o C");
                }
            } while (!validarRespuesta(respuesta));

            char letra = Character.toUpperCase(respuesta.charAt(0));
            boolean correcta = preguntasSeleccionadas[indicePregunta].comprobarRespuesta(letra);

            registrarRespuesta(correcta);
            if (correcta) {
                System.out.println("¡Correcto!");
            } else {
                System.out.println("¡Incorrecto!");
            }

        }
        mostrarResultado();

        GameRecord record = new GameRecord(nombreUsuario, LocalDateTime.now(), aciertos, errores);
        return record;
    }

    public void mostrarPregunta() {
        Pregunta p = preguntasSeleccionadas[indicePregunta];
        System.out.println("Pregunta " + (indicePregunta + 1) + " de " + numeroPreguntas);
        System.out.println("Categoria " + p.getCategoria());
        System.out.println("Enunciado: " + p.getEnunciado());

        for (Respuesta r : p.getRespuestas()) {
            System.out.println(r.getEtiqueta() + ") " + r.getTexto());
        }
    }

    public void registrarRespuesta(boolean correcta) {
        if (correcta) {
            aciertos++;
        } else {
            errores++;
        }
        indicePregunta++;
    }

    public boolean comprobarFinJuego() {
        return indicePregunta >= numeroPreguntas;
    }

    public void guardarRecord(GameRecord record) {
        estadisticas.add(record);
    }

    public double calcularPorcentaje() {
        return aciertos * 100.0 / numeroPreguntas;
    }

    public String obtenerMensaje(double porcentaje) {
        if (porcentaje == 100) {
            return MENSAJE_PERFECTO;
        } else if (porcentaje >= 67) {
            return MENSAJE_ALTO;
        } else if (porcentaje >= 34) {
            return MENSAJE_MEDIO;
        } else {
            return MENSAJE_BAJO;
        }
    }

    public void mostrarResultado() {
        double porcentaje = calcularPorcentaje();
        System.out.println(SEPARADOR);
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
        System.out.printf("Porcentaje de aciertos: %.2f%%%n" , porcentaje);
        System.out.println(obtenerMensaje(porcentaje));
    }
}


