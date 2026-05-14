package aprendizado_ativo.poo.getters_setters.conta_bancaria;

public class ContaBancaria {

    // Atributos privados (encapsulados): acesso controlado via getters e setters.
    private int numeroDaconta;
    private int saldo;

    // Atributo PÚBLICO: pode ser acessado e modificado diretamente de fora da classe.
    // Isso quebra o encapsulamento; o ideal seria torná-lo private e criar getter/setter.
    public String titular;

    // Getter: permite leitura do número da conta.
    public int getNumeroDaconta() {
        return numeroDaconta;
    }

    // Setter: permite escrita no número da conta.
    public void setNumeroDaconta(int numeroDaconta) {
        this.numeroDaconta = numeroDaconta;
    }

    // Getter: permite leitura do saldo.
    public int getSaldo() {
        return saldo;
    }

    // Setter: permite escrita no saldo.
    // Em um sistema real, a alteração do saldo viria de métodos como depositar() ou sacar(),
    // e não de um setter direto.
    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
}