package backend.servico;

import backend.modelo.DevolucaoInvalidaException;
import backend.modelo.Emprestimo;
import backend.modelo.item.Produto;
import backend.modelo.Pessoa;
import backend.repositorio.PessoaRepositorio;
import backend.repositorio.ProdutoRepositorio;
import backend.repositorio.ProdutosUso;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ServicoEmprestimo {
    private ProdutosUso produtoRepositorio;
    private PessoaRepositorio pessoaRepositorio;
    private List<Emprestimo> emprestimos;

    public ServicoEmprestimo(
            ProdutosUso produtoRepositorio,
            PessoaRepositorio pessoaRepositorio,
            List<Emprestimo> emprestimos) {
        this.produtoRepositorio = produtoRepositorio;
        this.pessoaRepositorio = pessoaRepositorio;
        this.emprestimos = emprestimos;
    }


    public Emprestimo criarEmprestimo(String nomePessoa, String matricula, String nomeProduto, String patrimonio) throws IOException {
        pessoaRepositorio = new PessoaRepositorio();
        produtoRepositorio = new ProdutoRepositorio();
        Emprestimo emprestado;

        if ((nomePessoa == null || matricula == null || patrimonio == null)) {
            return null;
        }
        Pessoa pessoa = pessoaRepositorio.getPessoa(matricula);
        Produto produto = produtoRepositorio.getProduto(patrimonio);
        emprestado = new Emprestimo(pessoa,  produto);
        return emprestado;
    }

    public ArrayList<Emprestimo> registrarDevolucao(String matricula, String patrimonio, ArrayList<Emprestimo> listaEmprestimos) throws DevolucaoInvalidaException {
        LocalDate data = LocalDate.now();
        for (Emprestimo e: listaEmprestimos){
            if (matricula.toLowerCase().trim().equals(e.getPessoa().getMatricula().toLowerCase().trim()));
            e.registrarDevolucao(data);
            listaEmprestimos.remove(e);
        }
        return listaEmprestimos;
    }
}