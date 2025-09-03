public abstract class Animal implements Prototype<Animal> {
    private String nome;
    private int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Construtor de cópia
    protected Animal(Animal other) {
        this.nome = other.nome;
        this.idade = other.idade;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }

    // Método comum para descrição
    public String baseInfo() {
        return "nome='" + nome + "', idade=" + idade;
    }

    @Override
    public abstract Animal cloneProto();

    @Override
    public String toString() {
        return "Animal {" + baseInfo() + "}";
    }
}
