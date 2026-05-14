package aprendizado_ativo.poo.getters_setters.idadade_pessoa;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto IdadePessoa (instância).
        IdadePessoa pessoa = new IdadePessoa();

        // Usa os setters para definir os valores dos atributos privados.
        pessoa.setNome("Matheus");
        pessoa.setIdade(18);

        // Exibe os dados usando os getters.
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Idade: " + pessoa.getIdade());

        // Chama o método que verifica a maioridade.
        System.out.print("Situação: ");
        pessoa.verificarIdade();
    }
}
