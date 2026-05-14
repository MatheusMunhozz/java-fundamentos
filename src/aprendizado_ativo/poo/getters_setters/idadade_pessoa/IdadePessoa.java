package aprendizado_ativo.poo.getters_setters.idadade_pessoa;

public class IdadePessoa {

    // Atributos privados (encapsulamento):
    // Só podem ser acessados via getters e setters.
    private String nome;
    private int idade;

    // Getters e Setters: controlam o acesso aos atributos.
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    // Método de comportamento: usa o getter getIdade() para verificar a maioridade.
    // Poderia usar diretamente o atributo 'idade', mas usar o getter é uma prática
    // que mantém a consistência caso a lógica de acesso mude no futuro.
    public void verificarIdade() {
        if (getIdade() >= 18) {
            System.out.println("É maior de idade");
        } else {
            System.out.println("Não é maior de idade");
        }
    }
}