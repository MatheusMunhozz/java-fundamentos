package desafios_praticos.encapsulamento.usuario_senha;

public class Usuario {
    private String senha;

    public Usuario(String senhaInicial) {
        this.senha = senhaInicial;
    }

    public void setSenha(String senhaAtual, String senhaNova) {
        if (this.senha.equalsIgnoreCase(senhaAtual)){
            this.senha = senhaNova;
            System.out.println("Senha atualizada com sucesso!");
        }else{
            System.out.println("Senha incorreta, não foi possivel alterar sua senha!");
        }
    }
}
