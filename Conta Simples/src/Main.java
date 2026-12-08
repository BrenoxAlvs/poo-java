public class Main {
    public static void main(String[] args) {

        ContaSimples titular1 = new ContaSimples("Breno Alves" , 200.00);
        ContaSimples titular2 = new ContaSimples("Lúcio Araújo" , 450.00);

        System.out.println("======= BANCO CENTRAL =======");
        System.out.println("TITULAR DA CONTA: " + titular1.titular);
        System.out.println("SALDO INICIAL: " + titular1.saldo + "R$");

        System.out.println("\nTITULAR DA CONTA: " + titular2.titular);
        System.out.println("SALDO INICIAL: " + titular2.saldo + "R$");

        titular1.depositar(450.00);
        titular2.depositar(325.00);

        titular1.exibirDados();
        titular2.exibirDados();
    }
}