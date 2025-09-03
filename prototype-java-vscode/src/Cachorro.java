public class Cachorro extends Animal {
    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    // Construtor de cópia
    private Cachorro(Cachorro other) {
        super(other);
        this.raca = other.raca;
    }

    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }

    @Override
    public Cachorro cloneProto() {
        return new Cachorro(this);
    }

    @Override
    public String toString() {
        return "Cachorro {" + baseInfo() + ", raca='" + raca + "'}";
    }
}
