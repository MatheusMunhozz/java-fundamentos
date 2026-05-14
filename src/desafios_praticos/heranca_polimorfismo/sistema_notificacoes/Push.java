package desafios_praticos.heranca_polimorfismo.sistema_notificacoes;

public class Push extends Notificacao{
    private String titulo;

    public Push(String destinatário, String mensagem, String titulo) {
        super(destinatário, mensagem);
        this.titulo = titulo;
    }

    @Override
    void enviar() {
        System.out.printf("\nEnviando Push para: %s\nTítulo: %s\nConteúdo: %s", destinatario, titulo, mensagem);
    }
}
