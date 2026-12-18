import java.time.LocalDate;
import java.util.ArrayList;

public class Estudios {
    private String nombre;
    private String ciudad;
    private String direccion;
    private String direccionWeb;
    private LocalDate fundacion;
    private String pais;
    private ArrayList<String> telefonos;

    public Estudios(String nombre, String ciudad, String direccion, String web, LocalDate fechaFundacion, String pais, ArrayList<String> telefonos) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.direccionWeb = web;
        this.fundacion = fechaFundacion;
        this.pais = pais;
        this.telefonos = new ArrayList<>(telefonos); // Faltaba esta línea
    }

    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
    public String getDireccion() { return direccion; }
    public String getDireccionWeb() { return direccionWeb; }
    public LocalDate getFundacion() { return fundacion; }
    public String getPais() { return pais; }
    public ArrayList<String> getTelefonos() { return telefonos; }

    @Override
    public String toString() {
        return nombre + " " + ciudad + ", " + pais;
    }
}