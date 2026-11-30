package backend.applicacao;

import backend.exceções.DevolucaoInvalidaException;
import backend.modelo.Emprestimo;
import backend.modelo.item.*;
import backend.modelo.Pessoa;
import backend.repositorio.PessoaRepositorio;
import backend.repositorio.ProdutoRepositorio;
import backend.servico.ServicoEmprestimo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    static void main(String[] args) throws IOException, DevolucaoInvalidaException {
        Scanner sc = new Scanner(System.in);
        ProdutoRepositorio acervo = new ProdutoRepositorio();
        PessoaRepositorio pessoa = new PessoaRepositorio();
        ServicoEmprestimo emprestimo = new ServicoEmprestimo();
        ArrayList<Emprestimo> listaEmprestimos = new ArrayList<>();

        ArrayList<Produto> produtosCarregados = acervo.carregarAcervo();
        ArrayList<Pessoa> pessoasCarregadas = pessoa.carregarPessoas();
        // Cadastrar
        while (true) {
            try {
                System.out.println("Sistema de Emprestimos de utensilios.");
                System.out.println("-----------------------------------------");
                System.out.println("1. Listar Produtos.");
                System.out.println("2. Cadastrar Produto.");
                System.out.println("3. Cadastrar Emprestimo.");
                System.out.println("4. Registrar Devolução.");
                System.out.println("5. Listar Emprestimos.");
                System.out.println("6. Sair");
                byte opcao = sc.nextByte();
                if (opcao == 1) {
                    for (Produto p : produtosCarregados) {
                        System.out.print("Tipo: " + p.getTipo() + " Patrimonio: " + p.getPatrimonio() + " Nome: " + p.getNome());
                        for (Emprestimo e: listaEmprestimos){
                            if (e.getProduto() == p){
                                System.out.println(" Está disponivel "+ false);
                            }
                        }
                        System.out.println(" Esta disponivel: " + true);
                    }
                } else if (opcao == 2) {
                    System.out.print("Tipo: ");
                    String tipo = sc.next();
                    System.out.print("Patrimonio: ");
                    String patrimonio = sc.next();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    Produto produto = acervo.cadastrarProduto(tipo, patrimonio, nome);
                    produtosCarregados.add(produto);

                } else if (opcao == 3) {
                    sc.nextLine();
                    System.out.print("Matricula: ");
                    String matricula = "202615029001";
                    //String matricula = sc.nextLine();

                    System.out.println("Escreva no formato: PAT-(numero)");
                    System.out.println("Patrimonio: ");
                    //String patrimonio = sc.nextLine();
                    String patrimonio = "PAT-1001";

                    listaEmprestimos.add(emprestimo.criarEmprestimo(matricula, patrimonio));

                }

                if (opcao == 4) {
                    // Registrar Devolucao;
                    if (listaEmprestimos == null) continue;
                    sc.nextLine();
                    System.out.println("Matricula: ");
                    //String matricula = sc.nextLine();
                    String matricula = "202615029001";
                    System.out.println("Escreva no formato: PAT-(numero)");
                    System.out.println("Patrimonio: ");
                    //String patrimonio = sc.nextLine();
                    String patrimonio = "PAT-1001";

                    listaEmprestimos = emprestimo.registrarDevolucao(matricula, patrimonio, listaEmprestimos);
                    System.out.println("Produto devolvido.");
                }

                if (opcao == 5) {
                    System.out.println("Produtos emprestados");
                    for (Emprestimo e : listaEmprestimos) {
                        System.out.println("Produto: " + e.getProduto().getNome() + " Emprestado para: " + e.getPessoa().getNome() + " No dia: " + e.getDiaEmprestado() +
                                " Data De Devolução Prevista: " + e.getDataPrevistaDeDevolucao());
                    }
                } else if (opcao == 6) {
                    break;
                }
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Valor Inválido, Insira apenas o número referente à opção.");
            }
        }
    }
}