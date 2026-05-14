package desafios_praticos.encapsulamento.carro;

public class Carro {

    private String modelo;
    private String placa;
    private int ano;

    public Carro(String nome, String placa, int ano) {
        this.modelo = nome;
        this.placa = placa;
        this.ano = ano;
    }

    public String getNome() {
        return modelo;
    }

    public void setNome(String nome) {
        this.modelo = nome;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }
}
