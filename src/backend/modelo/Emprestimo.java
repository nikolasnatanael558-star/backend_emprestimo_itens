package backend.modelo;

import backend.modelo.item.Produto;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

public class Emprestimo {
    private LocalDate diaEmprestado, dataPrevistaDeDevolucao, diaDevolvido;
    private boolean estaAberto, foiDevolvido;
    private Pessoa pessoa;
    private Produto produto;

    public Emprestimo(Pessoa pessoa, Produto produto) {
        this.pessoa = pessoa;
        this.produto = produto;
        diaEmprestado = LocalDate.now();
        produto.marcarComoEmprestado();
        this.dataPrevistaDeDevolucao = diaEmprestado.plusDays(produto.getTempoParaDevolucao());
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public LocalDate getDiaEmprestado() {
        return diaEmprestado;
    }

    public void setPessoa(Pessoa pessoa) {
        if (pessoa == null){
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        this.pessoa = pessoa;
    }

    public Produto getProduto() {
        return produto;
    }

    public LocalDate getDataPrevistaDeDevolucao() {
        return dataPrevistaDeDevolucao;
    }

    public void setProduto(Produto produto) {
        if (produto == null){
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        this.produto = produto;
    }

    public void registrarDevolucao(LocalDate dataDevolucao) throws DevolucaoInvalidaException {
        if (this.foiDevolvido) {
            throw new DevolucaoInvalidaException("O empréstimo do item " + produto.getPatrimonio() + " já foi devolvido.");
        }
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("A data de devolução não pode ser nula.");
        }
        if (dataDevolucao.isBefore(ChronoLocalDate.from(this.diaEmprestado))) {
            throw new IllegalArgumentException("A data de devolução não pode ser anterior à data do empréstimo.");
        }

        this.diaDevolvido = LocalDate.now();
        this.foiDevolvido = true;
        this.produto.marcarComoDisponivel();
    }
}