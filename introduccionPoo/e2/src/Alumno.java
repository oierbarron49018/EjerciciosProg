public class Alumno {
    private int codigo ;
    private String nombre;
    private String domicilio;
    private String telefono;

    public Alumno(int codigo, String nombre, String domicilio, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
    }

    public int getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return "Datos del Alumno:\n" +
                "Código:  " + codigo + "\n" +
                "Nombre:  " + nombre + "\n" +
                "Domicilio:  " + domicilio + "\n" +
                "Teléfono:  " + telefono;
    }
}
