public class Livro {
    String titulo;
    double preco;

    public Livro(String titulo, double preco) {
        this.titulo = titulo;
        this.preco = preco;
    }

    void exibirInfo() {
        System.out.println("Livro: " + titulo + " | Preço: " + preco);
    }
}