public class GestorReservas {
    private Reserva[] reservas;
    private int contador;

    public GestorReservas(){
        reservas= new Reserva[10];
        contador= 0;
    }

    public void agregarReserva(Reserva r){
        reservas[contador]= r;
        contador++;
    }
    public Reserva[] getRevservas(){
        return reservas;
    }

    public int getContador(){
        return contador;
    }
}


// AZUCAR!!