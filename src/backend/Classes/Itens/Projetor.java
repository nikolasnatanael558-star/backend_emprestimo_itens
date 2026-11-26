package backend.Classes.Itens;

import backend.Classes.Pessoa;

public class Projetor extends Produto implements Pagavel {
    static int tempoDeValidade=2;

    public Projetor(String nome, String patrimonio) {
        super(nome, patrimonio);
    }

    }
