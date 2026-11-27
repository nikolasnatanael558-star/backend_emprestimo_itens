package backend.Classes.Itens;

import backend.Classes.Pessoa;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Timer;

public abstract class Produto {
    private String nome, patrimonio;
    private Pessoa pessoa;
    private boolean foiemprestado=false, aplicarMulta;
    private int diasParaMulta;
    LocalDateTime diaEmprestado, diaDevolvido;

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

    public void produtoEmprestado(Pessoa pessoa){
        this.pessoa = pessoa;
        this.foiemprestado = true;
        diaEmprestado = LocalDateTime.now();

    }
    public void foiDevolvido(){
        diaDevolvido = LocalDateTime.now();
    }

}
