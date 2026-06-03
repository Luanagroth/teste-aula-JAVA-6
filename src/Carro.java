public class Carro {
    private String nome;
    private String marca;
    private String modelo;
    private int ano;
    private double preco;

    public Carro(String nome, String marca, String modelo, int ano, double preco) {
        this.nome = nome;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getPreco() {
        return preco;
    }
}
