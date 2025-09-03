public class Veiculo implements Prototype<Veiculo> {
    private String modelo;
    private String marca;
    private int ano;

    public Veiculo(String modelo, String marca, int ano) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
    }

    // Construtor de cópia
    private Veiculo(Veiculo other) {
        this.modelo = other.modelo;
        this.marca = other.marca;
        this.ano = other.ano;
    }

    @Override
    public Veiculo cloneProto() {
        return new Veiculo(this);
    }

    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public int getAno() { return ano; }

    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setAno(int ano) { this.ano = ano; }

    @Override
    public String toString() {
        return "Veiculo {modelo='" + modelo + "', marca='" + marca + "', ano=" + ano + "}";
    }
}
