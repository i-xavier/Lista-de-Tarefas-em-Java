package domain;

import java.time.LocalDateTime;
import java.util.Date;

public class Tarefa {
    private String tarefa;
    private String descricao;
    private EStatusTarefa status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Tarefa(String tarefa, String descricao){
        this.tarefa = tarefa;
        this.status = EStatusTarefa.NAO_FINALIZADA;
        this.createdAt = LocalDateTime.now();
        this.descricao = descricao;
    }

    public Tarefa(String tarefa){
        this(tarefa,"" );
    }

    public String getTarefa(){return this.tarefa;}

    public void setTarefa(String tarefa){

        this.tarefa = tarefa;
        this.atualizadoEm();
    }

    /*
    public boolean isFinalizada() {
        return this.getStatus() == EStatusTarefa.FINALIZADA;
    }*/

    public EStatusTarefa getStatus(){
        return this.status;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
        this.atualizadoEm();
    }

    public void setStatus(EStatusTarefa status) {
        this.status = status;
        this.atualizadoEm();
    }

    public void atualizadoEm() {
        this.updatedAt = LocalDateTime.now();
    }

    public void marcarTarefa(){
        if(this.getStatus() == EStatusTarefa.EM_PROGRESSO || this.getStatus() == EStatusTarefa.NAO_FINALIZADA){
            this.status = EStatusTarefa.FINALIZADA;
        } else {
            this.status = EStatusTarefa.NAO_FINALIZADA;
        }

        this.atualizadoEm();
    }


}
