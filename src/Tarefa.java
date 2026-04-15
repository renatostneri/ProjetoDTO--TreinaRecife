

import java.time.LocalDate;


public class Tarefa {
    private Long id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String status;
    private LocalDate dataConclusao;

    public Tarefa(Long id, String nome, String descricao, LocalDate dataInicio, LocalDate dataFim, String status, LocalDate dataConclusao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = status;
        this.dataConclusao = dataConclusao;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

}
