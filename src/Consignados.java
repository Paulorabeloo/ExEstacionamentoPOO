public class Consignados extends  Carros {

    private String nomeProp;
    private double valorDesejavelVenda;

    public Consignados(int codigo, String placa, int ano, String modelo, String nomeProp, double valorDesejavelVenda) {
        super(codigo, placa, ano, modelo);
        this.nomeProp = nomeProp;
        this.valorDesejavelVenda = valorDesejavelVenda;
    }


    @Override
    public boolean oferta(double valor) {
        return false;
    }
}
