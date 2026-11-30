package backend.repositorio;

import backend.modelo.Emprestimo;
import backend.modelo.item.*;
import backend.modelo.Pessoa;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PessoaRepositorio {
    Pessoa pessoa;
    Produto produto;
    Emprestimo emprestimo;

    public ArrayList<Pessoa> carregarPessoas() throws IOException {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        String leituraCaminhoPessoas = "Dados/pessoas.csv";
        //leitura do csv
        String nome;
        String matricula;
        try (BufferedReader leituraBancoDadosPessoas = new BufferedReader(new FileReader(leituraCaminhoPessoas))) {
            String linha;
            while ((linha = leituraBancoDadosPessoas.readLine()) != null) {
                linha.trim();
                if (linha.isEmpty() || linha.trim().startsWith("#")) continue;
                String[] partes = linha.split(";");
                if (partes.length != 2) continue;
                matricula = partes[0];
                nome = partes[1];
                pessoas.add(new Pessoa(nome, matricula));
            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return pessoas;
    }

    public Pessoa getPessoa(String matricula) throws IOException {
        ArrayList<Pessoa> pessoas = carregarPessoas();
        for (Pessoa p : pessoas) {
            if (p.getMatricula() != null && p.getMatricula().trim().equals(matricula.trim())) {
                return p;
            }
        }
        return null;
    }
}