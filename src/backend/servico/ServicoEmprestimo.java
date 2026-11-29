package backend.servico;

import backend.Entidades.Itens.Emprestimo;
import backend.Entidades.Itens.Produto;
import backend.Entidades.Pessoa;
import backend.repositório.PessoaRepositorio;
import backend.repositório.ProdutoRepositorio;

import java.io.IOException;
import java.util.ArrayList;


public abstract class ServicoEmprestimo {
    // baseado nos emprestimos
    public Emprestimo criarEmprestimo(String nomePessoa, String matricula, String nomeProduto, String patrimonio) throws IOException {
        PessoaRepositorio pessoaRepositorio = new PessoaRepositorio();
        ProdutoRepositorio produtoRepositorio = new ProdutoRepositorio();

        Pessoa pessoa = pessoaRepositorio.getPessoa(nomePessoa, matricula);
        Produto produto = produtoRepositorio.getProduto(patrimonio);
        try {
            return new Emprestimo(pessoa, produto);
        } catch (NullPointerException e) {
            return null;
        }

    }
}
