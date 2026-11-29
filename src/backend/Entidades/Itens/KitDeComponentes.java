package backend.Entidades.Itens;


public class KitDeComponentes extends Produto {
    public KitDeComponentes(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo() {
        return "Kit De Componentes";
    }

    @Override
    public long getTempoParaDevolucao() {
        return 0;
    }
}