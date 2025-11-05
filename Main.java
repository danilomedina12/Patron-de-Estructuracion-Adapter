public class Main {
    public static void main(String[] args){
        ProcesadorDePago procesadorLocal = new ProcesadorLocalDePagos();
        ProcesadorDePago procesadorExterno = new AdaptadorDePagoExterno(new APIDePagoExterna());

        procesadorLocal.pago(50.0);
        procesadorExterno.pago(50.0);

        System.out.println("Fin del programa");

    }
}
