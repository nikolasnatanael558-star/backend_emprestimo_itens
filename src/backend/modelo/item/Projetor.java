package backend.modelo.item;

public class Projetor extends Produto {
    static int tempoParaDevolucao=2;

    public Projetor(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo() {
        return "Projetor";
    }

    @Override
    public long getTempoParaDevolucao() {
        return tempoParaDevolucao;
    }
}
