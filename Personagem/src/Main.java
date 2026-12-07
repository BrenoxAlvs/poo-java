public class Main {
    public static void main(String[] args) {
        Personagem personagem1 = new Personagem("Arthur Morgan");
        Personagem personagem2 = new Personagem("Joel Miller");

        personagem1.receberDano(120);
        personagem2.receberDano(150);
        personagem2.curar(20);

        System.out.println(personagem1.nome + " está com " + personagem1.vida + " de vida.");
        System.out.println(personagem2.nome + " está com " + personagem2.vida + " de vida.");
    }
}