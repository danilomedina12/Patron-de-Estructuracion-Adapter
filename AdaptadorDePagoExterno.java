// adaptador 
public class AdaptadorDePagoExterno implements ProcesadorDePago{
    private APIDePagoExterna apiExterna;

    public AdaptadorDePagoExterno(APIDePagoExterna apiExterna){
        this.apiExterna = apiExterna;
    }

    public void pago(double monto){
        int centavos = (int) (monto * 100);
        apiExterna.realizarTransaccion(centavos);
    }
}
