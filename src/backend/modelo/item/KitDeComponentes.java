package backend.modelo.item;


public class KitDeComponentes extends Produto {
    private final long TEMPOPARADEVOLUCAO = 15;
    public KitDeComponentes(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo() {
        return "Kit De Componentes";
    }

    @Override
    public long getTempoParaDevolucao() {
        return TEMPOPARADEVOLUCAO;
    }
}