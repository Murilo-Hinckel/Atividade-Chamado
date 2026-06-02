public class SistemaDeChamado {
    /*adicionar
    proximo
    consultar
    tamanho*/
    long tamanho;
    Chamado fila;
    public Chamado consultar(){
        if (tamanho == 0)
            throw new RuntimeException("Vazio");
        return fila;
    }
    public long tamanho(){
        return tamanho;
    }
    public Chamado proximo(){
        if (tamanho == 0)
            throw new RuntimeException("Vazio");
        Chamado topo = fila;
        fila = fila.next;
        tamanho--;
        return topo;
    }
    public void adicionar(Chamado chamado){
        if (tamanho == 0) {
            fila = chamado;
            tamanho++;
            return;
        }

        Chamado c = fila;
        while (c != null) {
            if (c.next == null || c.next.prioridade < chamado.prioridade) {
                if (c.prioridade < chamado.prioridade)
                    c = null;

                break;
            }

            c = c.next;
        }

        if (c != null) {
            chamado.next = c.next;
            c.next = chamado;
        }
        else {
            chamado.next = fila;
            fila = chamado;
        }

        tamanho++;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Lista de chamados:\n");
        builder.append("{\n");
        Chamado c = fila;
        int i = 1;
        while (c != null) {
            builder.append(String.format("\tChamado %d: prioridade: %d, descrição: \"%s\"\n", i, c.prioridade, c.descricao));
            i++;
            c = c.next;
        }
        builder.append("}\n");
        return builder.toString();
    }


}
