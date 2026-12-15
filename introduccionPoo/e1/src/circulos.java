public class circulos {
    private double radio;

    public double calcularLongitud(double radio){
        double longitud = 2 * radio * Math.PI;
        return longitud;
    }
    public double calcularArea(double radio){
        double area = Math.PI * radio * radio;
        return area;
    }
    public double calcularVolumen(double radio){
        double volumen = 4 * Math.PI * radio * radio * radio / 3;
        return volumen;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
}
