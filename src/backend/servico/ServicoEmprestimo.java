package backend.servico;

import backend.Entidades.Itens.DevolucaoInvalidaException;
import backend.Entidades.Itens.Emprestimo;
import backend.Entidades.Itens.Produto;
import backend.Entidades.Pessoa;
import backend.repositório.PessoaRepositorio;
import backend.repositório.ProdutoRepositorio;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public abstract class ServicoEmprestimo {
    // baseado nos emprestimos

    public ArrayList<Emprestimo> listarEmprestimos(Pessoa pessoa, Produto produto){
        ArrayList<Emprestimo> arrayDeEmprestimos = new ArrayList<>();
        arrayDeEmprestimos.add(new Emprestimo(pessoa, produto));
        return arrayDeEmprestimos;
    }


    public Emprestimo criarEmprestimo(String nomePessoa, String matricula, String nomeProduto, String patrimonio) throws IOException {
        PessoaRepositorio pessoaRepositorio = new PessoaRepositorio();
        ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();
        Emprestimo emprestado;

        if ((nomePessoa == null || matricula == null || patrimonio == null)) {
            return null;
        }
        Pessoa pessoa = pessoaRepositorio.getPessoa(nomePessoa, matricula);
        Produto produto = produtoRepositorio.getProduto(patrimonio);
        emprestado = new Emprestimo(pessoa,  produto);
        return emprestado;
    }

    public ArrayList<Emprestimo> registrarDevolucao(String matricula, String patrimonio, ArrayList<Emprestimo> listaEmprestimos) throws DevolucaoInvalidaException {
        LocalDate data = LocalDate.now();
        for (Emprestimo e: listaEmprestimos){
            if (matricula.toLowerCase().trim().equals(e.getPessoa().getMatricula().toLowerCase().trim()));
            e.concluirDevolucao(data);
            listaEmprestimos.remove(e);
        }
        return listaEmprestimos;
    }
}