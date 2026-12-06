package principal;

/**
 * Clase encargada de almacenar y presentar los datos de un participante.
 * Aplica encapsulamiento: los atributos son privados y solo se acceden
 * mediante los métodos de la clase.
 */
public class ProcesarDatos {

    // Atributos privados del participante
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    /**
     * Recibe los datos desde la GUI y los almacena en los atributos privados.
     */
    public void capturarDatos(String matricula, String nombres,
                              String apellidos, String cuatrimestre) {
        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestre = cuatrimestre;
    }

    /**
     * Devuelve los datos almacenados en un formato legible.
     */
    public String presentarDatos() {
        return "Matrícula: " + matricula + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Cuatrimestre cursado: " + cuatrimestre;
    }

    /**
     * Indica si ya se capturaron datos.
     */
    public boolean tieneDatos() {
        return matricula != null;
    }
}
