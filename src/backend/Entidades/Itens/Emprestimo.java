package backend.Entidades.Itens;

import backend.Entidades.Pessoa;

import java.time.LocalDateTime;

public class Emprestimo {
    private LocalDateTime diaEmprestado, diaDevolvido;
    private Pessoa pessoa;
    private Produto produto;

    public Emprestimo(Pessoa pessoa, Produto produto) {
        this.pessoa = pessoa;
        this.produto = produto;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        if (pessoa == null){
            System.out.println("Pessoa não pode ser nula");
        }
        this.pessoa = pessoa;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        if (produto == null){
            System.out.println("Produto não pode ser nula");
        }
        this.produto = produto;
    }
}
