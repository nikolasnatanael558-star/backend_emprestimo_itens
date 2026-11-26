package backend.Classes.Itens;

import backend.Classes.Pessoa;

public class KitDeComponentes extends Produto implements Pagavel {
    public KitDeComponentes(String nome, Pessoa pessoa, boolean foiemprestado, boolean aplicarMulta) {
        super(nome, pessoa, foiemprestado, aplicarMulta);
    }

    public KitDeComponentes(String nome, String s) {
        super(nome);
    }

    @Override
    public boolean calcularMulta() {
        return false;
    }

    }
