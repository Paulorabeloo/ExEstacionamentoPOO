public class Main {
    public static void main(String[] args) {
        Proprios carro1 = new Proprios(20, "A42526", 2002, "Corvette", 20000, "16/06/2005");
        carro1.disponivel();
        carro1.imprimeDados();
        carro1.oferta(40000);
        carro1.venderCarro("Pedrin", 40000);
    }
}