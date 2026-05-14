package desafios_praticos.heranca_polimorfismo.sistema_notificacoes;

public class Sms extends Notificacao{

    public Sms(String destinatário, String mensagem) {
        super(destinatário, mensagem);
    }

    @Override
    void enviar() {
        System.out.printf("\nEnviando SMS para: %s\nMensagem: %s", destinatario, mensagem);    }
}
