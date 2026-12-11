import java.time.LocalDateTime;

public class GameRecord {

    //Atributos
    private String nombreUsuario;
    private LocalDateTime fechaHoraFin;
    private int aciertos;
    private int errores;

    //Constructor
    public GameRecord(String nombreUsuario, LocalDateTime fechaHoraFin, int aciertos, int errores) {
        this.nombreUsuario = nombreUsuario;
        this.fechaHoraFin = fechaHoraFin;
        this.aciertos = aciertos;
        this.errores = errores;
    }

    //Getters
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getErrores() {
        return errores;
    }
}
