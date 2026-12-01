package backend.repositorio;

import backend.modelo.item.KitDeComponentes;
import backend.modelo.item.Notebook;
import backend.modelo.item.Produto;
import backend.modelo.item.Projetor;

import java.io.*;
import java.util.ArrayList;
import java.util.Locale;

public class ProdutoRepositorio implements ProdutosUso {

    public ArrayList<Produto> carregarAcervo() {
        ArrayList<Produto> produtos = new ArrayList<>();
        String leituraCaminhoAcervo = "Dados/acervo.csv";
        //leitura do csv
        String tipo;
        String patrimonio;
        String nome;
        try (BufferedReader leituraBancoDadosAcervo = new BufferedReader(new FileReader(leituraCaminhoAcervo))) {
            String linha;
            while ((linha = leituraBancoDadosAcervo.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) continue;
                String[] partes = linha.split(";");
                if (partes.length >= 3) {
                    tipo = partes[0];
                    patrimonio = partes[1];
                    nome = partes[2];
                    produtos.add(instanciarClasse(tipo, patrimonio, nome));
                }
            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return produtos;
    }

    public Produto instanciarClasse(String tipo, String patrimonio, String nome){
        if (tipo.trim().toLowerCase().equals("notebook")){
            return new Notebook(nome, patrimonio);
        } else if (tipo.trim().toLowerCase().equals("projetor")) {
            return new Projetor(nome, patrimonio);
        } else if (tipo.trim().toLowerCase().equals("kit de componentes")) {
            return new KitDeComponentes(nome, patrimonio);
        }
        return null;
    }

    @Override
    public Produto cadastrarProduto(String tipo, String patrimonio, String nome) {
        String leituraCaminhoAcervo = "Dados/acervo.csv";
        ArrayList<Produto> produtos = carregarAcervo();
        for (Produto p : produtos) {
            if (patrimonio.equals(p.getPatrimonio())) {
                System.out.println("Valor Ja Existente.");
                return null;
            }
        }
        // Cadastro de produto
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(leituraCaminhoAcervo, true))) {
            String novoItem = tipo.trim() + ";" + patrimonio.trim() + ";" + nome.trim();
            bw.newLine(); // Pula a linha
            bw.write(novoItem);
        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo: " + e.getMessage());
        }
        return instanciarClasse(tipo, patrimonio, nome);
    }
    public Produto getProduto(String patrimonio){
        ArrayList<Produto> produtos = carregarAcervo();
        for (Produto p : produtos) {
            if (p.getPatrimonio() != null && !p.getPatrimonio().toLowerCase().trim().equals(patrimonio.trim().toLowerCase())) {
                return p;
            }
        }
        return null;
    }

}