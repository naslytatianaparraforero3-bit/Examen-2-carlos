public class Reserva {
    private  String codigo;
    private String nombrePelicula;
    private double cotoBase;

    public Reserva(String codigo, String nombrePelicula, double cotoBase){
        this.codigo = codigo;
        this.cotoBase= cotoBase;
        this.nombrePelicula = nombrePelicula;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCotoBase() {
        return cotoBase;
    }

    public String getNombrePelicula() {
        return nombrePelicula;
    }
    
    public void setCotoBase(double cotoBase) {
        this.cotoBase = cotoBase;
    }
    
    public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }

    public String obtenerDetalles(){
        return "codigo: " + codigo + "pelicula: " + nombrePelicula + "costo base: " + cotoBase;

    }
}




// I