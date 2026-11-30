package backend.modelo.item;


public class KitDeComponentes extends Produto {
    private long tempoParaDevolucao = 15;
    public KitDeComponentes(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo() {
        return "Kit De Componentes";
    }

    @Override
    public long getTempoParaDevolucao() {
        return tempoParaDevolucao;
    }
}