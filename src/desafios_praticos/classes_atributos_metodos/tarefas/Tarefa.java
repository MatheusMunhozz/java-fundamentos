package desafios_praticos.classes_atributos_metodos.tarefas;

public class Tarefa {
    String descricao;
    boolean concluida;

    public void exibir(){
        if (concluida){
            System.out.println("Tarefa: " + descricao + " - Status: Concluída");
        }else{
            System.out.println("Tarefa: " + descricao + " - Status: Pendente");
        }
    }
}
