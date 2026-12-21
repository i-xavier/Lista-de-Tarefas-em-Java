package domain;

public class Tarefa {
    private String tarefa;
    private boolean isFinalizada;

    public Tarefa(String tarefa){
        this.tarefa = tarefa;
        this.isFinalizada = false;
    }

    public String getTarefa(){return this.tarefa;}

    public void setTarefa(String tarefa){
        this.tarefa = tarefa;
    }

    public boolean isFinalizada() {
        return isFinalizada;
    }

    public void marcarTarefa(){
        if(this.isFinalizada()){
            this.isFinalizada = false;
        } else {
            this.isFinalizada = true;
        }
    }
}
