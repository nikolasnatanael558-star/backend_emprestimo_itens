package backend.Entidades.Itens;

import java.time.temporal.ChronoUnit;

public class Notebook extends Produto{
    public Notebook(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    @Override
    public String getTipo(){return "Notebook";}
}