package backend.Applicacao;

import backend.Entidades.Itens.*;
import backend.Entidades.Pessoa;
import backend.repositório.PessoaRepositorio;
import backend.repositório.ProdutoRepositorio;
import backend.servico.ServicoEmprestimo;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Controlador {
    static void main(String[] args) throws IOException, DevolucaoInvalidaException {
        Scanner sc = new Scanner(System.in);
        ProdutoRepositorio acervo = new ProdutoRepositorio();
        PessoaRepositorio pessoa = new PessoaRepositorio();
        ServicoEmprestimo emprestimo = new ServicoEmprestimo(){};
        ArrayList<Emprestimo> listaEmprestimos = new ArrayList<>();

        ArrayList<Produto> produtosCarregados = acervo.carregarAcervo();
        ArrayList<Pessoa> pessoasCarregadas = pessoa.carregarPessoas();
        // Cadastrar
        while (true) {

            System.out.println("Sistema de Emprestimos de utensilios.");
            System.out.println("-----------------------------------------");
            System.out.println("Escolha o valor referente a opção desejada: " +
                    "\n1. Listar Produtos. " +
                    "\n2. Cadastrar Produto." +
                    "\n3. Cadastrar Emprestimo." +
                    "\n4. Registrar Devolução. " +
                    "\n5. Listar Emprestimos em aberto."+
                    "\n6. Sair.");

            byte opcao = sc.nextByte();

            if (opcao == 1){
                for (Produto p: produtosCarregados) {
                    System.out.println("Tipo: "+p.getTipo()+" Patrimonio: "+p.getPatrimonio()+" Nome: "+ p.getNome());
                    if (listaEmprestimos == null) continue;
                    System.out.println("Esta disponivel: "+p.isEstaDisponivel());
                }
            } else if (opcao == 2) {
                System.out.print("Tipo: ");
                String tipo = sc.next();
                System.out.print("Patrimonio: ");
                String patrimonio = sc.next();
                sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                acervo.cadastrarProduto(tipo, patrimonio, nome);
            } else if (opcao == 3) {
                sc.nextLine();
                System.out.print("Nome da Pessoa: ");
                String nomePessoa = sc.nextLine();
                System.out.print("Matricula: ");
                String matricula = sc.nextLine();

                System.out.print("Nome do Produto: ");
                String nomeProduto = sc.nextLine();
                System.out.println("Escreva no formato: PAT-(numero)");
                System.out.println("Patrimonio: ");
                String patrimonio = sc.nextLine();

                listaEmprestimos.add(emprestimo.criarEmprestimo(nomePessoa, matricula, nomeProduto, patrimonio));
            }

            if (opcao == 4){
                // Registrar Devolucao;
                if (listaEmprestimos == null) continue;
                sc.nextLine();
                System.out.println("Matricula: ");
                String matricula = sc.nextLine();
                System.out.println("Escreva no formato: PAT-(numero)");
                System.out.println("Patrimonio: ");
                String patrimonio = sc.nextLine();

                listaEmprestimos = emprestimo.registrarDevolucao(matricula,patrimonio,listaEmprestimos);
                System.out.println("Produto devolvido.");
            }

            if (opcao == 5){
                System.out.println("Produtos emprestados");
                for (Emprestimo e: listaEmprestimos){
                    System.out.println("Produto: "+e.getProduto().getNome()+" Emprestado para: "+e.getPessoa().getNome()+"No dia: "+e.getDiaEmprestado());
                }
            }
        }
    }
}