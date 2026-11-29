package backend.Entidades.Itens;

import backend.Entidades.Pessoa;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;

public class Emprestimo {
    private LocalDateTime diaEmprestado, dataPrevistaDeDevolucao, diaDevolvido;
    private boolean estaAberto, foiDevolvido;
    private Pessoa pessoa;
    private Produto produto;

    public Emprestimo(Pessoa pessoa, Produto produto) {
        this.pessoa = pessoa;
        this.produto = produto;
        diaEmprestado = LocalDateTime.now();
        produto.setEstaDisponivel(false);
    }

    public void mostrarEmprestimo(){
        System.out.println("------------------------");
        System.out.println(pessoa.getNome()+" Pegou "+produto.getNome());
        System.out.print("Dia emprestado: "+diaEmprestado+"Data de Devolução Prevista: "+getProduto().getTempoParaDevolucao());
    }

    public void registrarDevolucao(){
        diaDevolvido = LocalDateTime.now();
        produto.setEstaDisponivel(false);
        this.estaAberto = false;
    }

    public void pegarEmprestado(Pessoa pessoa, Produto produto){}

    public Pessoa getPessoa() {
        return pessoa;
    }

    public LocalDateTime getDiaEmprestado() {
        return diaEmprestado;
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
            System.out.println("Produto não pode ser nulo");
        }
        this.produto = produto;
    }

    public void concluirDevolucao(LocalDate dataDevolucao) throws DevolucaoInvalidaException {
        if (this.foiDevolvido) {
            throw new DevolucaoInvalidaException(
                    "O empréstimo do item " + produto.getPatrimonio() + " já foi devolvido."
            );
        }
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("A data de devolução não pode ser nula.");
        }
        if (dataDevolucao.isBefore(ChronoLocalDate.from(this.diaEmprestado))) {
            throw new IllegalArgumentException(
                    "A data de devolução não pode ser anterior à data do empréstimo."
            );
        }

        this.dataPrevistaDeDevolucao = diaDevolvido;
        this.foiDevolvido = true;
        this.produto.marcarComoDisponivel();
    }
}
