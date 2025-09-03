public class Gato extends Animal {
    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }

    // Construtor de cópia
    private Gato(Gato other) {
        super(other);
        this.cor = other.cor;
    }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    @Override
    public Gato cloneProto() {
        return new Gato(this);
    }

    @Override
    public String toString() {
        return "Gato {" + baseInfo() + ", cor='" + cor + "'}";
    }
}
