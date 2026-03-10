import java.util.ArrayList; // Importa ArrayList para armazenar listas
import java.util.Scanner;   // Importa Scanner para entrada de dados

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // Scanner para ler dados do teclado

        // Lista que guarda os livros cadastrados
        ArrayList<Livros> acervo = new ArrayList<>();

        // Lista que guarda os usuários cadastrados
        ArrayList<Usuario> usuarios = new ArrayList<>();

        int opcao = 0; // Variável que guarda a opção do menu

        // Enquanto a opção for diferente de 7 o menu continua aparecendo
        while (opcao != 7) {

            // Menu do sistema
            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Listar acervo");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Pegar livro emprestado");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Cadastrar livro");
            System.out.println("6 - Cadastrar usuário");
            System.out.println("7 - Sair");

            // Usuário escolhe uma opção
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o ENTER do Scanner

            // Estrutura para executar cada opção do menu
            switch (opcao) {

                case 1:

                    // Lista todos os livros do acervo
                    System.out.println("\n=== ACERVO DE LIVROS ===");

                    for (Livros livro : acervo) {

                        System.out.println("Título: " + livro.getTitulo());
                        System.out.println("Autor: " + livro.getAutor());

                        // Verifica se o livro já foi emprestado
                        if (livro.isEmprestado()) {
                            System.out.println("Status: Já foi emprestado");
                        } else {
                            System.out.println("Status: Disponível");
                        }

                        System.out.println("----------------------");
                    }

                    break;

                case 2:

                    // Lista todos os usuários cadastrados
                    System.out.println("\n=== LISTA DE USUÁRIOS ===");

                    for (Usuario u : usuarios) {

                        System.out.println("Nome: " + u.getNome());
                        System.out.println("Telefone: " + u.getTelefone());
                        System.out.println("Email: " + u.getEmail());
                        System.out.println("----------------------");

                    }

                    break;

                case 3:

                    // Emprestar livro
                    System.out.print("Digite o título do livro: ");
                    String tituloEmprestar = scanner.nextLine();

                    // Procura o livro no acervo
                    for (Livros livro : acervo) {

                        if (livro.getTitulo().equalsIgnoreCase(tituloEmprestar)) {

                            // Verifica se o livro está disponível
                            if (!livro.isEmprestado()) {

                                livro.pegarEmprestado(); // Marca o livro como emprestado
                                System.out.println("Livro emprestado com sucesso.");

                            } else {

                                System.out.println("Livro já está emprestado.");

                            }

                        }

                    }

                    break;

                case 4:

                    // Devolver livro
                    System.out.print("Digite o título do livro: ");
                    String tituloDevolver = scanner.nextLine();

                    // Procura o livro no acervo
                    for (Livros livro : acervo) {

                        if (livro.getTitulo().equalsIgnoreCase(tituloDevolver)) {

                            // Verifica se ele realmente está emprestado
                            if (livro.isEmprestado()) {

                                livro.devolver(); // Marca o livro como devolvido
                                System.out.println("Livro devolvido com sucesso.");

                            } else {

                                System.out.println("Esse livro não está emprestado.");

                            }

                        }

                    }

                    break;

                case 5:

                    // Cadastro de um novo livro
                    System.out.print("Digite o título do livro: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Digite o autor do livro: ");
                    String autor = scanner.nextLine();

                    // Cria um novo objeto livro
                    Livros novoLivro = new Livros(titulo, autor);

                    // Adiciona o livro na lista do acervo
                    acervo.add(novoLivro);

                    System.out.println("Livro cadastrado com sucesso.");

                    break;

                case 6:

                    // Cadastro de novo usuário
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o telefone: ");
                    String telefone = scanner.nextLine();

                    System.out.print("Digite o email: ");
                    String email = scanner.nextLine();

                    // Cria um novo objeto usuário
                    Usuario novoUsuario = new Usuario(nome, telefone, email);

                    // Adiciona o usuário na lista
                    usuarios.add(novoUsuario);

                    System.out.println("Usuário cadastrado com sucesso.");

                    break;

                case 7:

                    // Encerra o programa
                    System.out.println("Encerrando o sistema...");

                    break;

                default:

                    // Caso o usuário digite uma opção inválida
                    System.out.println("Opção inválida.");

            }

        }

        scanner.close(); // Fecha o scanner

//Switch-case O que é: Estrutura de decisão para escolher uma ação de acordo com o número que o usuário digitar.
//For-each O que é: Forma de scannear todos os elementos de uma lista.
//Boolean O que é: Tipo de dado que só aceita verdadeiro ou falso 
//ArrayList O que é: Uma lista que guarda vários objetos (livros ou usuários).
    }

}