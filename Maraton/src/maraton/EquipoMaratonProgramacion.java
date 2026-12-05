package maraton;

public class EquipoMaratonProgramacion {
    public String nombreEquipo;
    public String universidad;
    public String lenguajeProgramacion;
    public Programador[] programadores;
    public int tamanoEquipo;

    public EquipoMaratonProgramacion(String nombreEquipo, String universidad, String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        this.tamanoEquipo = 0;
        this.programadores = new Programador[3];
    }

    public boolean estaLleno() {
        return tamanoEquipo == programadores.length;
    }

    public void anadir(Programador programador) throws Exception {
        if (estaLleno()) {
            throw new Exception("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    public static void validarCampo(String campo) throws Exception {
        if (campo.isEmpty()) {
            throw new Exception("El campo no puede estar vacío.");
        }
        if (campo.length() >= 20) {
            throw new Exception("La longitud no debe ser igual o superior a 20 caracteres.");
        }
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre o apellido no puede tener dígitos.");
            }
        }
    }
}