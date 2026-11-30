package backend.modelo.item;

public class Projetor extends Produto {
    private final int TEMPOPARADEVOLUCAO=2;

    public Projetor(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo() {
        return "Projetor";
    }

    @Override
    public long getTempoParaDevolucao() {
        return TEMPOPARADEVOLUCAO;
    }
}