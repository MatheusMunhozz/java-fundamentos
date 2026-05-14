package desafios_praticos.heranca_polimorfismo.sistema_notificacoes;

public class Notificacao {
    protected String destinatario;
    protected  String mensagem;

    public Notificacao(String destinatário, String mensagem) {
        this.destinatario = destinatário;
        this.mensagem = mensagem;
    }

    void enviar(){};
}

