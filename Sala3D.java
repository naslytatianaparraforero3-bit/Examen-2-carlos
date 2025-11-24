public class Sala3D extends Reserva{

    private double valorLentes;

    public Sala3D(String codigo, String nombrePelicula,  double cotoBase, double valorLentes){
        super(codigo, nombrePelicula, cotoBase);
        this.valorLentes= valorLentes;
    }

    @Override

    public String obtenerDetalles(){
        return super.obtenerDetalles() + "valor lentes: " + valorLentes;
    }
    public double getValorLentes(){
        return  valorLentes;
    }
}


// You