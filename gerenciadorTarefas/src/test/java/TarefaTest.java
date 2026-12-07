import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TarefaTest {

    private int id = 0;
    private String descricao = "Estudar para a prova.";
    private String dataCriacao = "01/01/2027";
    private String status = "fazer";
    private String prazoFinal = "31/01/2027";
    private String urgencia = "media";


    @Test
    @DisplayName("Deve criar uma nova tarefa com os dados repassados.")
    void deveCriarTarefaComIdRepassado() {
        Tarefa tarefa = new Tarefa(id, descricao, dataCriacao, status, prazoFinal, urgencia);

        assertEquals(id, tarefa.getId());
        assertEquals(descricao, tarefa.getDescricao());
        assertEquals(dataCriacao, tarefa.getDataCriacao());
        assertEquals(status, tarefa.getStatus());
        assertEquals(prazoFinal, tarefa.getPrazoFinal());
        assertEquals(urgencia, tarefa.getUrgencia());
    }

    @Test
    @DisplayName("Deve recusar um ID negativo.")
    void deveRecusarIdNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Tarefa(-1, descricao, dataCriacao, status, prazoFinal, urgencia));
    }

    @Test
    @DisplayName("Deve recusar uma descrição vazia ou com menos de 5 caracteres.")
    void deveRecusarDescricaoVaziaOuComMenosDe5Caracteres() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Tarefa(id, "",  dataCriacao, status, prazoFinal, urgencia));
        assertThrows(
                IllegalArgumentException.class,
                () -> new Tarefa(id, "   ",  dataCriacao, status, prazoFinal, urgencia));
        assertThrows(
                IllegalArgumentException.class,
                () -> new Tarefa(id, "1234",  dataCriacao, status, prazoFinal, urgencia));
    }
}
