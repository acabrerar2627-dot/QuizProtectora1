import java.util.Arrays;
import java.util.Random;

public class BancoPreguntas {

    //Atributos
    private String[] categorias;
    private Pregunta[][] preguntasPorCategoria;

    //Constructor
    public BancoPreguntas() {
        categorias = new String[2];
        preguntasPorCategoria = new Pregunta[2][20];
        cargarPreguntas();
    }

    //Getters

    //Metodos
    public Pregunta[] obtenerPreguntasAleatorias(int categoria, int cantidad) {
        Pregunta[] resultado = new Pregunta[cantidad];
        Pregunta[] copia = Arrays.copyOf(preguntasPorCategoria[categoria], preguntasPorCategoria[categoria].length);

        Random random = new Random();
        for (int i = copia.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Pregunta temporal = copia[i];
            copia[i] = copia[j];
            copia[j] = temporal;
        }

        for (int k = 0; k < cantidad; k++) {
            resultado[k] = copia[k];
        }

        return resultado;
    }

    public void cargarPreguntas() {
        categorias[0] = "Cuidados y bienestar animal";
        categorias[1] = "Adopción y tenencia responsable";
        preguntasPorCategoria[0][0] = new Pregunta(
                "¿Con qué frecuencia debe tener agua una mascota?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Una vez al dia", false),
                        new Respuesta('B', "Siempre disponible", true),
                        new Respuesta('C', "Solo después de comer", false)
                }
        );
        preguntasPorCategoria[0][1] = new Pregunta(
                "¿Qué necesita un perro para mantenerse activo?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Paseos y ejercicios", true),
                        new Respuesta('B', "Dormir todo el dia", false),
                        new Respuesta('C', "Comer más cantidad", false)
                }
        );
        preguntasPorCategoria[0][2] = new Pregunta(
                "¿Cuantas veces suele comer un perro adulto?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Una vez por semana", false),
                        new Respuesta('B', "Una vez al dia", false),
                        new Respuesta('C', "Dos veces al dia", true)
                }
        );
        preguntasPorCategoria[0][3] = new Pregunta(
                "¿Por qué debemos cepillar a nuestra mascota?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Para cambiar su color", false),
                        new Respuesta('B', "Para cuidar su pelaje", true),
                        new Respuesta('C', "Para evitar que duerma", false)
                }
        );
        preguntasPorCategoria[0][4] = new Pregunta(
                "¿Qué debemos hacer si nuestra mascota está enferma?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Esperar siempre a que mejore", false),
                        new Respuesta('B', "Darle comida extra", false),
                        new Respuesta('C', "Llevarla al veterinario", true)
                }
        );
        preguntasPorCategoria[0][5] = new Pregunta(
                "¿Para qué sirven las vacunas?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Para prevenir enfermedades", true),
                        new Respuesta('B', "Para aumentar su peso", false),
                        new Respuesta('C', "Para mejorar su pelaje", false)
                }
        );
        preguntasPorCategoria[0][6] = new Pregunta(
                "¿Es importante limpiar el arenero de un gato?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "No, nunca", false),
                        new Respuesta('B', "Solo una vez al mes", false),
                        new Respuesta('C', "Sí, regularmente", true)
                }
        );
        preguntasPorCategoria[0][7] = new Pregunta(
                "¿Qué necesitan los gatos para afilar sus uñas?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Un rascador", true),
                        new Respuesta('B', "Un collar", false),
                        new Respuesta('C', "Una manta", false)
                }
        );
        preguntasPorCategoria[0][8] = new Pregunta(
                "¿Por qué necesitan descansar los animales?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Para evitar jugar", false),
                        new Respuesta('B', "Para recuperar energia", true),
                        new Respuesta('C', "Para no comer", false)
                }
        );
        preguntasPorCategoria[0][9] = new Pregunta(
                "¿Qué debemos hacer si nuestro perro se moja bajo la lluvia?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Dejarlo mojado", false),
                        new Respuesta('B', "Bañarlo otra vez", false),
                        new Respuesta('C', "Secarlo adecuadamente", true)
                }
        );
        preguntasPorCategoria[0][10] = new Pregunta(
                "¿Es seguro dejar a una mascota dentro de un coche bajo el sol?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Sí, si tiene comida", false),
                        new Respuesta('B', "No, es peligroso", true),
                        new Respuesta('C', "Sí, si tiene juguetes", false)
                }
        );
        preguntasPorCategoria[0][11] = new Pregunta(
                "¿Cómo podemos prevenir los parásitos?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Con tratamientos preventivos", true),
                        new Respuesta('B', "Evitando los paseos", false),
                        new Respuesta('C', "Dándole mas comida", false)
                }
        );
        preguntasPorCategoria[0][12] = new Pregunta(
                "¿Qué alimento puede ser tóxico para los perros?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Zanahoria", false),
                        new Respuesta('B', "Pollo cocido", false),
                        new Respuesta('C', "Chocolate", true)
                }
        );
        preguntasPorCategoria[0][13] = new Pregunta(
                "¿Por qué es importante jugar con nuestra mascota?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Para estimularla y entretenerla", true),
                        new Respuesta('B', "Para que no duerma", false),
                        new Respuesta('C', "Para que coma más", false)
                }
        );
        preguntasPorCategoria[0][14] = new Pregunta(
                "¿Qué necesita un animal para sentirse seguro?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Ruido constante", false),
                        new Respuesta('B', "Un entorno tranquilo", true),
                        new Respuesta('C', "Estar siempre solo", false)
                }
        );
        preguntasPorCategoria[0][15] = new Pregunta(
                "¿Cuándo debemos cortar las uñas de una mascota?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Todos los dias", false),
                        new Respuesta('B', "Nunca", false),
                        new Respuesta('C', "Cuando sea necesario", true)
                }
        );
        preguntasPorCategoria[0][16] = new Pregunta(
                "¿Qué debemos hacer si encontramos una garrapata?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Ignorarla", false),
                        new Respuesta('B', "Consultar cómo retirarla correctamente", true),
                        new Respuesta('C', "Cubrirla con pintura", false)
                }
        );
        preguntasPorCategoria[0][17] = new Pregunta(
                "¿Es importante limpiar la cama del animal?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Sí, por higiene", true),
                        new Respuesta('B', "No, nunca", false),
                        new Respuesta('C', "Solo cuando la mascota lo pida", false)
                }
        );
        preguntasPorCategoria[0][18] = new Pregunta(
                "¿Qué debemos ofrecer a nuestra mascota cuando hace mucho calor?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Más ejercicio al sol", false),
                        new Respuesta('B', "Menos agua", false),
                        new Respuesta('C', "Sombra y agua fresca", true)
                }
        );
        preguntasPorCategoria[0][19] = new Pregunta(
                "¿Cuándo debemos llevar a nuestra mascota al veterinario?",
                categorias[0],
                new Respuesta[]{
                        new Respuesta('A', "Solo cuando sea muy mayor", false),
                        new Respuesta('B', "Para revisiones periódicas", true),
                        new Respuesta('C', "Nunca si parece sana", false)
                }
        );

        preguntasPorCategoria[1][0] = new Pregunta(
                "¿Qué significa adoptar una mascota?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Comprar un juguete", false),
                        new Respuesta('B', "Darle un hogar", true),
                        new Respuesta('C', "Conseguir un animal temporalmente", false)
                }
        );
        preguntasPorCategoria[1][1] = new Pregunta(
                "¿Qué debemos valorar antes de adoptar?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Si podemos responsabilizarnos de ella", true),
                        new Respuesta('B', "Si tiene un color bonito", false),
                        new Respuesta('C', "Si está de moda", false)
                }
        );
        preguntasPorCategoria[1][2] = new Pregunta(
                "¿Una mascota es un juguete?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Sí, para divertirse", false),
                        new Respuesta('B', "Solo cuando es pequeña", false),
                        new Respuesta('C', "No, es una responsabilidad", true)
                }
        );
        preguntasPorCategoria[1][3] = new Pregunta(
                "¿Qué debemos hacer antes de adoptar?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Elegir el nombre únicamente", false),
                        new Respuesta('B', "Informarnos sobre sus necesidades", true),
                        new Respuesta('C', "Comprar muchos juguetes", false)
                }
        );
        preguntasPorCategoria[1][4] = new Pregunta(
                "¿Qué significa el abandono animal?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Dejar a un animal sin protección ni cuidados", true),
                        new Respuesta('B', "Llevarlo al veterinario", false),
                        new Respuesta('C', "Buscarle una familia responsable", false)
                }
        );
        preguntasPorCategoria[1][5] = new Pregunta(
                "¿Dónde podemos adoptar un animal?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "En una tienda de juguetes", false),
                        new Respuesta('B', "En cualquier supermercado", false),
                        new Respuesta('C', "En una protectora o refugio", true)
                }
        );
        preguntasPorCategoria[1][6] = new Pregunta(
                "¿Cómo podemos identificar a un perro o gato?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Con un collar de colores", false),
                        new Respuesta('B', "Mediante un microchip cuando corresponde", true),
                        new Respuesta('C', "Con una placa sin datos", false)
                }
        );
        preguntasPorCategoria[1][7] = new Pregunta(
                "¿Qué debemos hacer si ya no podemos cuidar de nuestra mascota?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Abandonarla", false),
                        new Respuesta('B', "Dejarla en la calle", false),
                        new Respuesta('C', "Buscar una solución responsable", true)
                }
        );
        preguntasPorCategoria[1][8] = new Pregunta(
                "¿Es buena idea regalar animales por sorpresa?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "No, debe ser una decisión meditada", true),
                        new Respuesta('B', "Sí, siempre", false),
                        new Respuesta('C', "Sí, especialmente a niños pequeños", false)
                }
        );
        preguntasPorCategoria[1][9] = new Pregunta(
                "¿Qué implica tener una mascota?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Solo comprar comida", false),
                        new Respuesta('B', "Tiempo, dinero y cuidados", true),
                        new Respuesta('C', "Únicamente darle cariño", false)
                }
        );
        preguntasPorCategoria[1][10] = new Pregunta(
                "¿Qué debemos hacer con los excrementos del perro?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Dejarlos en el suelo", false),
                        new Respuesta('B', "Cubrirlos con hojas", false),
                        new Respuesta('C', "Recogerlos", true)
                }
        );
        preguntasPorCategoria[1][11] = new Pregunta(
                "¿Podemos abandonar a nuestra mascota durante las vacaciones?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "No, debemos buscar una alternativa", true),
                        new Respuesta('B', "Sí, si tiene comida", false),
                        new Respuesta('C', "Sí, durante unos dias", false)
                }
        );
        preguntasPorCategoria[1][12] = new Pregunta(
                "¿Por qué es importante la esterilización?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Para que el animal duerma más", false),
                        new Respuesta('B', "Para evitar camadas no deseadas", true),
                        new Respuesta('C', "Para cambiar su comportamiento siempre", false)
                }
        );
        preguntasPorCategoria[1][13] = new Pregunta(
                "¿Qué debemos hacer si encontramos un animal perdido?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Quedárnoslo directamente", false),
                        new Respuesta('B', "Ignorarlo", false),
                        new Respuesta('C', "Avisar a las autoridades o servicios de protección animal", true)
                }
        );
        preguntasPorCategoria[1][14] = new Pregunta(
                "¿Cuánto dura la responsabilidad de adoptar?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Toda la vida del animal", true),
                        new Respuesta('B', "Hasta que crezca", false),
                        new Respuesta('C', "Un año", false)
                }
        );
        preguntasPorCategoria[1][15] = new Pregunta(
                "¿Cómo debemos educar a nuestra mascota?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Mediante castigos fisicos", false),
                        new Respuesta('B', "Con paciencia y respeto", true),
                        new Respuesta('C', "Gritándole constantemente", false)
                }
        );
        preguntasPorCategoria[1][16] = new Pregunta(
                "¿Qué debemos preparar antes de viajar con nuestra mascota?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Nada, puede viajar de cualquier manera", false),
                        new Respuesta('B', "Solo sus juguetes", false),
                        new Respuesta('C', "Sus necesidades y un transporte adecuado", true)
                }
        );
        preguntasPorCategoria[1][17] = new Pregunta(
                "¿Es correcto maltratar a un animal para educarlo?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "No, debemos educarlo sin violencia", true),
                        new Respuesta('B', "Sí, si no obedece", false),
                        new Respuesta('C', "Solo cuando es pequeño", false)
                }
        );
        preguntasPorCategoria[1][18] = new Pregunta(
                "¿Qué debemos comprobar antes de adoptar?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Si combina con nuestros muebles", false),
                        new Respuesta('B', "Si nuestro hogar es adecuado", true),
                        new Respuesta('C', "Si tiene el mismo tamaño que otros animales", false)
                }
        );
        preguntasPorCategoria[1][19] = new Pregunta(
                "¿Qué debemos hacer si nuestra mascota se pierde?",
                categorias[1],
                new Respuesta[]{
                        new Respuesta('A', "Esperar varios días", false),
                        new Respuesta('B', "No hacer nada", false),
                        new Respuesta('C', "Comunicarlo y buscarla inmediatamente", true)
                }
        );





    }

    //Getter
    public String[] getCategorias() {
        return categorias;
    }

    public int obtenerCantidadPreguntas(int categoria) {
        return preguntasPorCategoria[categoria].length;
    }
}
