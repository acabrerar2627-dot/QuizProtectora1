import java.util.Scanner;

public class Principal {

    //Atributos
    private QuizEngine motor;

    //Metodos
    public static void main(String[] args) {
        Principal programa = new Principal();
        programa.iniciarPrograma();
    }

    public void iniciarPrograma(){
        motor = new QuizEngine(new BancoPreguntas());

        boolean jugarOtra;
        do {
            GameRecord record = motor.iniciarPartida();
            motor.guardarRecord(record);
            jugarOtra = preguntarVolverAJugar();
        } while (jugarOtra);

        mostrarEstadisticas();
    }

    public boolean preguntarVolverAJugar(){
        Scanner scanner =  new Scanner(System.in);
        String respuesta;

        do{
            System.out.println("¿Quieres jugar otra vez? (S/N)");
            respuesta = scanner.nextLine();
            if(!respuesta.equalsIgnoreCase("S") && !respuesta.equalsIgnoreCase("N")){
                System.out.println("Error: solo se admite S o N");
            }
    } while (!respuesta.equalsIgnoreCase("S") && !respuesta.equalsIgnoreCase("N"));

        return respuesta.equalsIgnoreCase("S");
    }

    public void mostrarEstadisticas(){
        System.out.println("----------------------------------------");
        System.out.println("ESTADÍSTICAS DE LA SESIÓN");
        for (GameRecord r : motor.getEstadisticas()){
            System.out.println(r.getNombreUsuario() + " | " + r.getFechaHoraFin() + " | Aciertos: " + r.getAciertos() + " | Errores: " + r.getErrores());
        }
    }
}