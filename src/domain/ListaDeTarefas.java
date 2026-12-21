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
        this.listaTarefa.put(this.gerarId(), new Tarefa(novaTarefa));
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

    public void marcarTarefa(Long id){
        Tarefa marcarTarefa = this.buscarTarefa(id);
        marcarTarefa.marcarTarefa();
    }

    public void mostrarLista(){
        if (this.listaTarefa == null || this.listaTarefa.isEmpty()){
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        System.out.println("Tarefas em progresso:");
        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            if(!(item.getValue().isFinalizada())){
                System.out.println("[] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }

        System.out.println("Tarefas finalizadas:");
        for(Map.Entry<Long, Tarefa> item: this.listaTarefa.entrySet()){
            if(item.getValue().isFinalizada()){
                System.out.println("[x] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public String toString(){
        if(this.listaTarefa.isEmpty()){
            return "Lista está vazia";
        } else {
            return "Último item: " + this.listaTarefa.lastEntry().getKey() + " " + this.listaTarefa.lastEntry().getValue();
        }
    }

}
