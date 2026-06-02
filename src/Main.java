public class Main {
    public static void main(String[] args) {
        SistemaDeChamado sistemaDeChamado = new SistemaDeChamado();
        Chamado chamado = new Chamado(0, "Uma pessoa normal");
        sistemaDeChamado.adicionar(chamado);
        chamado = new Chamado(1, "Uma pessoa grávida");
        sistemaDeChamado.adicionar(chamado);
        chamado = new Chamado(0, "Outra pessoa normal");
        sistemaDeChamado.adicionar(chamado);
        System.out.println(sistemaDeChamado);
    }
}