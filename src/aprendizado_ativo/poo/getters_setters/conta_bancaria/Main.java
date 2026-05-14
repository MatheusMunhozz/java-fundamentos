package aprendizado_ativo.poo.getters_setters.conta_bancaria;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto ContaBancaria (instância).
        ContaBancaria conta = new ContaBancaria();

        // Usa os setters para definir os valores dos atributos privados.
        conta.setNumeroDaconta(12345);
        conta.setSaldo(1500);

        // Atributo público pode ser acessado e modificado diretamente (quebra o encapsulamento).
        // Não precisa de getter/setter.
        conta.titular = "Matheus Munhoz";

        // Exibe os dados usando os getters.
        System.out.println("Número da conta: " + conta.getNumeroDaconta());
        System.out.println("Saldo: R$ " + conta.getSaldo());

        // Exibe o atributo público diretamente.
        System.out.println("Titular: " + conta.titular);
    }
}
