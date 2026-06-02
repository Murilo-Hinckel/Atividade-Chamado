public class Chamado {
    int prioridade;
    String descricao;
    Chamado next;

    public Chamado(int prioridade, String descricao){
        this.prioridade = prioridade;
        this.descricao = descricao;
    }

}
