public class ContaSimples {
    String titular;
    double saldo;

    public ContaSimples(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    void depositar(double valor) {
        saldo += valor;
    }

    void exibirDados() {
        System.out.println("\nTITULAR DA CONTA: " + titular);
        System.out.println("SALDO ATUALIZADO: " + saldo);
    }

}
