package backend.modelo.item;

public class Notebook extends Produto{
    long tempoParaDevolucao = 7;
    public Notebook(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo(){return "Notebook";}

    @Override
    public long getTempoParaDevolucao() {
        return tempoParaDevolucao;
    }
}
