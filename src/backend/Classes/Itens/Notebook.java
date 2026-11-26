package backend.Classes.Itens;

import backend.Classes.Pessoa;

public class Notebook extends Produto{
    public Notebook(String nome, Pessoa pessoa, boolean foiemprestado, boolean aplicarMulta) {
        super(nome, pessoa, foiemprestado, aplicarMulta);
    }

    public Notebook(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

}