package org.example.domain;

import java.time.LocalDateTime;

public class Tarefa {
    private String tarefa;
    private EStatusTarefa status;
    private String createdAt;
    private String updatedAt;

    public Tarefa() {};

    public Tarefa(String tarefa){
        this.tarefa = tarefa;
        this.status = EStatusTarefa.NAO_FINALIZADA;
        this.createdAt = LocalDateTime.now().toString();
        this.updatedAt = this.createdAt;
    }


    public String getTarefa(){return this.tarefa;}

    public void setTarefa(String tarefa){

        this.tarefa = tarefa;
        this.atualizadoEm();
    }

    public EStatusTarefa getStatus(){
        return this.status;
    }

    public void setStatus(EStatusTarefa status) {
        this.status = status;
        this.atualizadoEm();
    }

    public void atualizadoEm() {
        this.updatedAt = LocalDateTime.now().toString();
    }

}
