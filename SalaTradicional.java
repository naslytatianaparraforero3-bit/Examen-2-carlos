public class SalaTradicional extends Reserva{

    private int duracionMin;

    public SalaTradicional(String codigo, String nombrePelicula,  double cotoBase, int duracionMin){
        super(codigo, nombrePelicula, cotoBase);
        this.duracionMin= duracionMin;
    }

    @Override
     
    public String obtenerDetalles(){
        return super.obtenerDetalles() + "duracion: " + duracionMin + "min";

    }
}







// Like