// implementación actual propia
public class ProcesadorLocalDePagos implements ProcesadorDePago{
    
    public void pago(double monto){
        System.out.println("Procesando pago local de: $" + monto);
    }
}
