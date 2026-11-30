package backend.servico;

import backend.modelo.DevolucaoInvalidaException;
import backend.modelo.Emprestimo;

import java.io.IOException;
import java.util.ArrayList;

public interface servico {
    public Emprestimo criarEmprestimo(String nomePessoa, String matricula, String nomeProduto, String patrimonio) throws IOException;

    public ArrayList<Emprestimo> registrarDevolucao(String matricula, String patrimonio, ArrayList<Emprestimo> listaEmprestimos) throws DevolucaoInvalidaException;

}
