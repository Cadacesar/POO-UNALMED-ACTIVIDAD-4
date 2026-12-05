package excvend;

public class Vendedor {
    public String nombre;
    public String apellido;
    public int edad;
    
    public Vendedor(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    public int compEdad (int edad) {
        int r;
        if (edad < 18 && edad >= 0) {
            return r = 1;
            }
        else if (edad >= 0 && edad <= 120){
            this.edad = edad;
            return r = 0;
        }
        else {
            return r = 2;
        }
    }
}
