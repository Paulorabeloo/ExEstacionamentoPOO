import java.sql.SQLOutput;

public abstract class Carros {

    private int codigo;
    private String placa;
    private int ano;
    private String modelo;
    private boolean disponibilidade;
    private String nomeVendedor;

    public Carros(int codigo, String placa, int ano, String modelo) {
        this.codigo = codigo;
        this.placa = placa;
        this.ano = ano;
        this.modelo = modelo;
        disponibilidade =  true;
        nomeVendedor =  "";
    }

    public String getNomeVendedor() {
        return nomeVendedor;
    }

    public void setNomeVendedor(String nomeVendedor) {
        this.nomeVendedor = nomeVendedor;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public boolean disponivel(){
        if(disponibilidade == true){
            System.out.println("ESTÁ DISPONIVEL");
            return true;
        }
        System.out.println("NÃO ESTÁ DISPONIVEL");
        return false;
    }

    public void imprimeDados(){
        System.out.println("DADOS DO CARRO: ");
        System.out.println("CÓDIGO DO CARRO: " + getCodigo());
        System.out.println("PLACA DO CARRO: " + getPlaca());
        System.out.println("ANO DO CARRO: " + getAno());
        System.out.println("MODELO DO CARRO: " + getModelo());
        System.out.println("DISPONIBILIDADE: " + disponivel());
        System.out.println("NOME DO VENDEDOR: " + getNomeVendedor());
    }

    public abstract boolean oferta(double valor);

    public boolean venderCarro(String vendedor, double valorVenda){
        disponibilidade = false;
        System.out.println("Vendido (não disponível)");
        nomeVendedor = vendedor;
        return disponibilidade;
    }
}

