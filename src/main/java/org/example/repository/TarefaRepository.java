package org.example.repository;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.domain.ListaDeTarefas;
import org.example.domain.Tarefa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;

public class TarefaRepository {
    private final ObjectMapper conversor;

    public TarefaRepository() {

        this.conversor = new ObjectMapper();
        conversor.registerModule(new JavaTimeModule());
    }

    public void salvar(ListaDeTarefas lista) throws IOException {
        String json = conversor.writeValueAsString(lista.getListaTarefa());
        Path destino = this.destinoArquivo();
        Files.writeString(
                destino,
                json,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }

    public ListaDeTarefas carregar() throws IOException {
        Path arquivoOrigem = this.destinoArquivo();

        ListaDeTarefas lista = new ListaDeTarefas();

        if (Files.exists(arquivoOrigem)) {
            lista.setListaTarefa(conversor.readValue(
                    arquivoOrigem.toFile(),
                    new TypeReference<LinkedHashMap<Long, Tarefa>>() {
                    }
            ));
        }

        return lista;
    }


    public Path destinoArquivo() throws IOException {
        Path arquivoDestino = Path.of("json", "tarefas.json");

        Files.createDirectories(arquivoDestino.getParent());

        return arquivoDestino;
    }


}

