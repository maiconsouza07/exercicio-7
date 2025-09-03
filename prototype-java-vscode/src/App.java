public class App {
    public static void main(String[] args) {
        System.out.println("==== Exercício 1: Veiculo com Prototype ====");
        Veiculo v1 = new Veiculo("Civic", "Honda", 2020);
        Veiculo v2 = v1.cloneProto();
        v2.setAno(2021); // mudar algo no clone para mostrar independência
        System.out.println("Original: " + v1);
        System.out.println("Clone   : " + v2);

        System.out.println("\n==== Exercício 2: Animal -> Cachorro & Gato com Prototype ====");
        Cachorro c1 = new Cachorro("Rex", 5, "Labrador");
        Cachorro c2 = c1.cloneProto();
        c2.setRaca("Golden Retriever"); // alterar o clone

        Gato g1 = new Gato("Mimi", 3, "Branco");
        Gato g2 = g1.cloneProto();
        g2.setCor("Preto"); // alterar o clone

        System.out.println("Cachorro original: " + c1);
        System.out.println("Cachorro clone   : " + c2);
        System.out.println("Gato original    : " + g1);
        System.out.println("Gato clone       : " + g2);
    }
}
