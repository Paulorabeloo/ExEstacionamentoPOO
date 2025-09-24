public class Proprios extends Carros {

    private double valorCompra;
    private String dataCompra;

    public Proprios(int codigo, String placa, int ano, String modelo, double valorCompra, String dataCompra) {
        super(codigo, placa, ano, modelo);
        this.valorCompra = valorCompra;
        this.dataCompra = dataCompra;
    }

    @Override
    public boolean oferta(double valor) {
        return false;
    }
}
