package backend.servico;

import backend.exceções.DevolucaoInvalidaException;
import backend.modelo.Emprestimo;
import backend.modelo.item.Produto;
import backend.modelo.Pessoa;
import backend.repositorio.PessoaRepositorio;
import backend.repositorio.ProdutoRepositorio;
import backend.repositorio.ProdutosUso;

import java.io.IOException;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;


public class ServicoEmprestimo {
    private ProdutoRepositorio produtoRepositorio;
    private PessoaRepositorio pessoaRepositorio;

    public Emprestimo criarEmprestimo(String matricula, String patrimonio) throws IOException {
        pessoaRepositorio = new PessoaRepositorio();
        produtoRepositorio = new ProdutoRepositorio();
        Emprestimo emprestado;

        if ((matricula == null || patrimonio == null)) {
            return null;
        }
        Pessoa pessoa = pessoaRepositorio.getPessoa(matricula);
        Produto produto = produtoRepositorio.getProduto(patrimonio);
        produto.setEstaDisponivel(false);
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