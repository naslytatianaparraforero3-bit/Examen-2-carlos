public class Main {

    public static void main(String[] args){
        GestorReservas gestor = new GestorReservas();
        Reserva t1= new SalaTradicional("T01 ", "Valiente ", 15000 ,  180); 
        Reserva t2= new SalaTradicional("T02 ", "El extraño mundo de Jack ", 15000 ,  190); 

        Reserva d1= new Sala3D("D01 ", "Transformers: el último caballero ", 25000 ,  200);
        Reserva d2= new Sala3D("D02 ", "El conjuro 2 ", 25000 ,  200);

        gestor.agregarReserva(d2);
        gestor.agregarReserva(d1);
        gestor.agregarReserva(t1);
        gestor.agregarReserva(t2);
        
        double total= 0;
        for(int i = 0; i < gestor.getContador(); i++){
            Reserva r = gestor.getRevservas()[i];
            System.out.println(r.obtenerDetalles());

            if (r instanceof Sala3D) {
                Sala3D temp= (Sala3D) r;
                total += r.getCotoBase() + temp.getValorLentes();

            }else{
                total += r.getCotoBase();
            }
        }
        System.out.println("Su total apagar es: " + total);
        
    }
}


// :3