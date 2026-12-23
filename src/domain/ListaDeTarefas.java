package domain;
import java.util.LinkedHashMap;
import java.util.Map;

public class ListaDeTarefas {
    LinkedHashMap<Long,Tarefa> listaTarefa;

    public ListaDeTarefas(){
        this.listaTarefa = new LinkedHashMap<>();
    }

    public Long gerarId(){
        Long id;

        if(this.listaTarefa == null || this.listaTarefa.isEmpty()){
            return 1L;
        }

        id = this.listaTarefa.lastEntry().getKey();
        return ++id;
    }

    public Tarefa buscarTarefa(Long id){
        return this.listaTarefa.getOrDefault(id, null);
    }

    public void adicionarTarefa(String novaTarefa){
        this.adicionarTarefa(novaTarefa, "");
    }

    public void adicionarTarefa(String novaTarefaNome, String novaTarefaDescricao){
        this.listaTarefa.put(this.gerarId(), new Tarefa(novaTarefaNome, novaTarefaDescricao));
    }

    public void adicionarTarefa(Tarefa novaTarefa){
        this.listaTarefa.put(this.gerarId(), novaTarefa);
    }

    public void apagarTarefa(Long id){
        this.listaTarefa.remove(id);
    }



    public void alterarTarefa(Long id, String novaTarefa){
        Tarefa mudarTarefa = this.buscarTarefa(id);
        mudarTarefa.setTarefa(novaTarefa);

    }

    public void alterarDescricao(Long id, String novaTarefaDescricao){
        Tarefa mudarTarefa = this.buscarTarefa(id);
        mudarTarefa.setDescricao(novaTarefaDescricao);

    }

    public void alterarStatus(Long id, EStatusTarefa statusTarefa){
        Tarefa mudarTarefa = this.buscarTarefa(id);
        mudarTarefa.setStatus(statusTarefa);

    }

    public void emProgresso(Long id){
        Tarefa mudarTarefa = this.buscarTarefa(id);
        mudarTarefa.setStatus(EStatusTarefa.EM_PROGRESSO);
    }

    public void marcarTarefa(Long id){
        Tarefa marcarTarefa = this.buscarTarefa(id);
        marcarTarefa.marcarTarefa();

    }

    public void mostrarListaCompleta(){
        if (this.listaTarefa == null || this.listaTarefa.isEmpty()){
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            System.out.println(item.getKey() + " - " + item.getValue().getTarefa());
        }

    }

    public void mostrarListaToDo(){

        if (this.listaTarefa == null || this.listaTarefa.isEmpty()){
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            if(item.getValue().getStatus() == EStatusTarefa.NAO_FINALIZADA){
                System.out.println("[] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public void mostrarListaDone(){

        if (this.listaTarefa == null || this.listaTarefa.isEmpty()){
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            if(item.getValue().getStatus() == EStatusTarefa.FINALIZADA){
                System.out.println("[x] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public void mostrarListaProgress(){

        if (this.listaTarefa == null || this.listaTarefa.isEmpty()){
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            if(item.getValue().getStatus() == EStatusTarefa.EM_PROGRESSO){
                System.out.println("[] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public LinkedHashMap<Long, Tarefa> getListaTarefa() {
        return listaTarefa;
    }

    public String toString(){
        if(this.listaTarefa.isEmpty()){
            return "Lista está vazia";
        } else {
            return "Último item: " + this.listaTarefa.lastEntry().getKey() + " " + this.listaTarefa.lastEntry().getValue();
        }
    }

}
