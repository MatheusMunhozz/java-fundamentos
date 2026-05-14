package aprendizado_ativo.fundamentos_basicos.foreach_instanceof.animal;

public class Main {
    public static void main(String[] args) {

        // Polimorfismo: a variável 'animal' é do tipo Animal (superclasse),
        // mas o objeto real no heap é um Cachorro (subclasse).
        Animal animal = new Cachorro();

        // instanceof: verifica se o objeto referenciado por 'animal'
        // é realmente uma instância da classe Cachorro (ou de uma subclasse dela).
        // Retorna true ou false.
        if (animal instanceof Cachorro) {

            // Cast: converte a referência de Animal para Cachorro.
            // Necessário para acessar métodos exclusivos de Cachorro.
            // Sem o cast, a variável 'animal' só enxerga os métodos de Animal.
            Cachorro cachorro = (Cachorro) animal;

            System.out.println("É um animal.Cachorro! ✅");
        } else {
            System.out.println("O objeto não é um animal.Cachorro.");
        }
    }
}