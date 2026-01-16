package Sistema;

import Entidades.*;

import java.util.Scanner;
import java.util.List;

public class Main {

    private static listaTelefonica lista = new listaTelefonica();
    private static Scanner scanf = new Scanner(System.in);

    public static void main(String[] args) {
                int opcao = 0;

                while (true) {
                    exibirMenu();

                    try {
                        opcao = Integer.parseInt(scanf.nextLine());

                        switch (opcao) {
                            case 1:
                                adicionarContatoPessoal();
                                break;
                            case 2:
                                adicionarContatoEmpresarial();
                                break;
                            case 3:
                                lista.exibirTodosContatos();
                                break;
                            case 4:
                                lista.listarContatosPessoais();
                                break;
                            case 5:
                                lista.listarContatosEmpresariais();
                                break;
                            case 6:
                                buscarContato();
                                break;
                            case 7:
                                removerContato();
                                break;
                            case 8:
                                System.out.println("\n👋 Encerrando aplicação...");
                                scanf.close();
                                return;
                            default:
                                System.out.println("\n✗ Opção inválida!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("\n✗ Por favor, digite um número válido!");
                    }
                }
            }

            private static void exibirMenu() {
                System.out.println("\n╔══════════════════════════════════════╗");
                System.out.println("║     📱 LISTA TELEFÔNICA 📱          ║");
                System.out.println("╚══════════════════════════════════════╝");
                System.out.println("1. Adicionar Contato Pessoal");
                System.out.println("2. Adicionar Contato Empresarial");
                System.out.println("3. Exibir Todos os Contatos");
                System.out.println("4. Exibir Contatos Pessoais");
                System.out.println("5. Exibir Contatos Empresariais");
                System.out.println("6. Buscar Contato");
                System.out.println("7. Remover Contato");
                System.out.println("8. Sair");
                System.out.print("Escolha uma opção: ");
            }

            private static void adicionarContatoPessoal() {
                System.out.println("\n========== ADICIONAR CONTATO PESSOAL ==========");

                System.out.print("ID: ");
                String id = scanf.nextLine();

                System.out.print("Nome: ");
                String nome = scanf.nextLine();

                System.out.print("Telefone: ");
                String telefone = scanf.nextLine();

                System.out.print("Email: ");
                String email = scanf.nextLine();

                System.out.print("Data de Nascimento (DD/MM/YYYY): ");
                String dataNascimento = scanf.nextLine();

                System.out.print("Endereço: ");
                String endereco = scanf.nextLine();

                contatoPessoal contato = new contatoPessoal(id, nome, telefone, email, dataNascimento, endereco);
                lista.adicionarContato(contato);
            }

            private static void adicionarContatoEmpresarial() {
                System.out.println("\n========== ADICIONAR CONTATO EMPRESARIAL ==========");

                System.out.print("ID: ");
                String id = scanf.nextLine();

                System.out.print("Nome: ");
                String nome = scanf.nextLine();

                System.out.print("Telefone Pessoal: ");
                String telefone = scanf.nextLine();

                System.out.print("Email: ");
                String email = scanf.nextLine();

                System.out.print("Empresa: ");
                String empresa = scanf.nextLine();

                System.out.print("Cargo: ");
                String cargo = scanf.nextLine();

                System.out.print("Telefone Corporativo: ");
                String telefoneCorporativo = scanf.nextLine();

                contatoEmpresarial contato = new contatoEmpresarial(id, nome, telefone, email,
                        empresa, cargo, telefoneCorporativo);
                lista.adicionarContato(contato);
            }

            private static void buscarContato() {
                System.out.println("\n========== BUSCAR CONTATO ==========");
                System.out.print("Digite o nome (ou parte dele): ");
                String nome = scanf.nextLine();

                List<Contato> resultados = lista.buscarContatoPorNome(nome);

                if (resultados.isEmpty()) {
                    System.out.println("\n Nenhum contato encontrado!");
                } else {
                    System.out.println("\n Contatos encontrados:");
                    for (Contato c : resultados) {
                        c.exibirMenu();
                    }
                }
            }

            private static void removerContato() {
                System.out.println("\n========== REMOVER CONTATO ==========");
                System.out.print("Digite o ID do contato: ");
                String id = scanf.nextLine();

                lista.removerContato(id);
            }
        }