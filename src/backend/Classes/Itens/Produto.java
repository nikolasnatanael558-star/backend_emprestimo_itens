package backend.Classes.Itens;

import backend.Classes.Pessoa;

import java.util.Timer;

public abstract class Produto {
    private String nome;
    private String patrimonio;
    private Pessoa pessoa;
    private boolean foiemprestado=false;
    private boolean aplicarMulta;

    public Produto(String nome, String patrimonio, Pessoa pessoa, boolean foiemprestado, boolean aplicarMulta) {
        this.nome = nome;
        this.patrimonio = patrimonio;
        this.pessoa = pessoa;
        this.foiemprestado = foiemprestado;
        this.aplicarMulta = aplicarMulta;
    }

    public Produto(String nome, String patrimonio) {
        this.nome = nome;
        this.patrimonio = patrimonio;
    }

    public void emprestarProduto(Pessoa pessoa){
        this.foiemprestado = true;


    }

}
