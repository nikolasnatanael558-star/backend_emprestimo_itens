package backend.Controlador;

import backend.Classes.Itens.KitDeComponentes;
import backend.Classes.Itens.Notebook;
import backend.Classes.Itens.Projetor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Controlador {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Cadastrar
        while (true) {

                System.out.println("Sistema de Emprestimos de utensilios.");
                System.out.println("-----------------------------------------");
                System.out.println("Escolha o valor referente a opção desejada: " +
                        "\n1. Listar Produtos. " +
                        "\n2.Listar Emprestimos " +
                        "\n3. Cadastrar Produto" +
                        "\n4. Registrar Emprestimo. " +
                        "\n5. Registrar Devolução." +
                        "\n6. Sair.");

                byte opcao = sc.nextByte();
                if (opcao == 1) {
                    ArrayList<KitDeComponentes> produtoKitComponentes = new ArrayList<>();
                    ArrayList<Notebook> produtoNotebooks = new ArrayList<>();
                    ArrayList<Projetor> produtoProjetor = new ArrayList<>();

                    String leituraCaminhoAcervo = "Dados/acervo - acervo.csv";
                    //leitura do csv
                    try (BufferedReader leituraBancoDadosAcervo = new BufferedReader(new FileReader(leituraCaminhoAcervo))) {
                        String linha;
                        while ((linha = leituraBancoDadosAcervo.readLine()) != null) {
                            String[] arrayAcervo = linha.split(";");
                            System.out.println(arrayAcervo[0]);
                            if (arrayAcervo.length >= 2) {
                                if (arrayAcervo[0] == "Kit De Componentes") {
                                    KitDeComponentes kit = new KitDeComponentes(arrayAcervo[1], arrayAcervo[2]);
                                    produtoKitComponentes.add(kit);
                                }
                                if (arrayAcervo[0] == "Notebook") {
                                    Notebook notebook = new Notebook(arrayAcervo[1], arrayAcervo[2]);
                                    produtoNotebooks.add(notebook);
                                }
                                if (arrayAcervo[0] == "Projetor") {
                                    Projetor projetor = new Projetor(arrayAcervo[1], arrayAcervo[2]);
                                    produtoProjetor.add(projetor);

                                }
                            }
                        }
                    } catch (IOException e) {
                        System.err.println("Erro ao ler o arquivo: " + e.getMessage());
                    }
                }
                break;
            }
        }
    }
}
