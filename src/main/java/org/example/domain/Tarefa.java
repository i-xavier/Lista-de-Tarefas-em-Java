package org.example.domain;

import java.time.LocalDateTime;

public class Tarefa {
    private String tarefa;
    private EStatusTarefa status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    public Tarefa(String tarefa) {
        this.tarefa = tarefa;
        this.status = EStatusTarefa.NAO_FINALIZADA;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public Tarefa() {
    }


    public String getTarefa() {
        return this.tarefa;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
        this.atualizadoEm();
    }

    public EStatusTarefa getStatus() {
        return this.status;
    }

    public void setStatus(EStatusTarefa status) {
        this.status = status;
        this.atualizadoEm();
    }

    public void atualizadoEm() {
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
