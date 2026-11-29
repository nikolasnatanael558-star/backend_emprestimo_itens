package backend.repositório;

import backend.Entidades.Itens.KitDeComponentes;
import backend.Entidades.Itens.Notebook;
import backend.Entidades.Itens.Produto;
import backend.Entidades.Itens.Projetor;

import java.io.*;
import java.util.ArrayList;

public class ProdutoRepositorio implements ProdutosUso {

    public ArrayList<Produto> carregarCSV() {
        ArrayList<Produto> produtos = new ArrayList<>();
        String leituraCaminhoAcervo = "Dados/acervo - acervo.csv";
        //leitura do csv
        String tipo;
        String patrimonio;
        String nome;
        try (BufferedReader leituraBancoDadosAcervo = new BufferedReader(new FileReader(leituraCaminhoAcervo))) {
            String linha;
            while ((linha = leituraBancoDadosAcervo.readLine()) != null) {
                linha.trim();
                if (linha.isEmpty() || linha.trim().startsWith("#")) continue;
                String[] partes = linha.split(";");
                if (partes.length >= 3) {
                    tipo = partes[0];
                    patrimonio = partes[1];
                    nome = partes[2];

                    if (tipo.trim().toLowerCase().equals("notebook")){
                        produtos.add(new Notebook(nome, patrimonio));
                    } else if (tipo.trim().toLowerCase().equals("projetor")) {
                        produtos.add(new Projetor(nome, patrimonio));
                    } else if (tipo.trim().toLowerCase().equals("kit de componentes")) {
                        produtos.add(new KitDeComponentes(nome, patrimonio));
                    }
                }
            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return produtos;
    }

    @Override
    public void cadastrarProduto(String nome, String patrimonio, String item) {
        String leituraCaminhoAcervo = "Dados/acervo - acervo.csv";
        // Cadastro de emprestimo
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(leituraCaminhoAcervo, true))) {
            String novoItem = nome + ";" + patrimonio + ";" + item;

            bw.newLine(); // Pula a linha
            bw.write(novoItem);
        } catch (IOException e) {
            System.err.println("Erro ao escrever no arquivo: " + e.getMessage());
        }
    }
}