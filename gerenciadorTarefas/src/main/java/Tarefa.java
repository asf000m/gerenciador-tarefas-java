import java.util.concurrent.ExecutionException;

public class Tarefa {

    private int id;
    private String descricao;
    private String dataCriacao;
    private String status;
    private String prazoFinal;
    private String urgencia;


    Tarefa(int id, String descricao, String dataCriacao, String status, String prazoFinal, String urgencia) {

        if (id < 0) {
            throw new IllegalArgumentException("O ID da tarefa não pode ser negativo.");
        }

        if (descricao.length() < 5 || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição deve ser preenchida com no mínimo 5 caracteres.");
        }

        this.id = id;
        this.descricao = descricao;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.prazoFinal = prazoFinal;
        this.urgencia = urgencia;
    }


    // Getters
    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public String getStatus() {
        return status;
    }

    public String getPrazoFinal() {
        return prazoFinal;
    }

    public String getUrgencia() {
        return urgencia;
    }
}
