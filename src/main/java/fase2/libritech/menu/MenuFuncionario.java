package fase2.libritech.menu;

import java.sql.Connection;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import fase2.libritech.dao.EmprestimoDAO;
import fase2.libritech.dao.LivroDAO;
import fase2.libritech.dao.RelatorioDAO;
import fase2.libritech.dao.UsuarioDAO;
import fase2.libritech.entities.Emprestimo;
import fase2.libritech.entities.Livro;

public class MenuFuncionario {

    public static void exibir(Connection conn) {

        int opcao;

        do {

            String menu =
                    """
                    1 - Cadastrar Livro
                    2 - Realizar Empréstimo
                    3 - Renovar Empréstimo
                    4 - Realizar Devolução
                    5 - Excluir Livro
                    6 - Relatórios
                    7 - Sair
                    """;

            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {

                case 1:
                    cadastrarLivro(conn);
                    break;

                case 2:
                    realizarEmprestimo(conn);
                    break;

                case 3:
                    renovarEmprestimo(conn);
                    break;

                case 4:
                    devolverLivro(conn);
                    break;

                case 5:
                    excluirLivro(conn);
                    break;

                case 6:
                    gerarRelatorios(conn);
                    break;
            }

        } while (opcao != 7);
    }
    private static void cadastrarLivro(Connection conn) {

        try {

            Livro livro = new Livro();

            livro.setTitulo(JOptionPane.showInputDialog("Título"));

            livro.setAutor(JOptionPane.showInputDialog("Autor"));

            livro.setIsbn(JOptionPane.showInputDialog("ISBN"));

            livro.setPrecoCusto(Double.parseDouble(JOptionPane.showInputDialog("Preço")));

            livro.setEstoque(Integer.parseInt(JOptionPane.showInputDialog("Estoque")));

            LivroDAO dao = new LivroDAO(conn);

            dao.salvar(livro);

            JOptionPane.showMessageDialog(null,"Livro cadastrado com sucesso.");

        } catch (SQLException e) {

        	if (e.getMessage().contains("Duplicate entry")) {

                JOptionPane.showMessageDialog(null,
                        "Já existe um livro cadastrado com esse ISBN.");

            } else {

                JOptionPane.showMessageDialog(null,
                        """
                        ERRO: Acesso Negado!

                        Seu perfil de usuário
                        não possui permissão para
                        cadastrar livros no sistema.
                        """);
            }

        }catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    private static void realizarEmprestimo(Connection conn) {

        try {

            int idUsuario = Integer.parseInt(JOptionPane.showInputDialog("ID Usuário"));

            int idLivro = Integer.parseInt(JOptionPane.showInputDialog("ID Livro"));

            UsuarioDAO usuarioDAO = new UsuarioDAO(conn);

            LivroDAO livroDAO = new LivroDAO(conn);

            EmprestimoDAO emprestimoDAO = new EmprestimoDAO(conn);

            Emprestimo emprestimo = new Emprestimo(usuarioDAO.buscarPorId(idUsuario), livroDAO.buscarPorId(idLivro));

            emprestimoDAO.salvar(emprestimo);

            JOptionPane.showMessageDialog(null, "Empréstimo realizado.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog( null,
                    """
                    ERRO: Acesso Negado!

                    Seu perfil de usuário
                    não possui permissão para
                    realizar registros no sistema.
                    """);

        }catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    private static void excluirLivro(
            Connection conn) {

        try {

            int id = Integer.parseInt(JOptionPane.showInputDialog("ID do Livro"));

            LivroDAO dao =new LivroDAO(conn);

            dao.excluir(id);

            JOptionPane.showMessageDialog(null, "Livro excluído.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    """
                    ERRO: Acesso Negado!

                    Seu perfil de usuário
                    não possui permissão para
                    excluir registros do sistema.
                    """);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    private static void renovarEmprestimo(Connection conn) {

        try {

            int idEmprestimo = Integer.parseInt(JOptionPane.showInputDialog("ID do empréstimo:"));

            EmprestimoDAO dao = new EmprestimoDAO(conn);

            dao.renovarEmprestimo(idEmprestimo);

            JOptionPane.showMessageDialog(null, "Empréstimo renovado com sucesso.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    """
                    ERRO: Acesso Negado!

                    Seu perfil de usuário
                    não possui permissão para
                    realizar registros no sistema.
                    """);

        }catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    private static void devolverLivro(Connection conn) {

        try {

            int idEmprestimo = Integer.parseInt(JOptionPane.showInputDialog("ID do empréstimo:"));

            EmprestimoDAO dao = new EmprestimoDAO(conn);

            dao.realizarDevolucao(idEmprestimo);

            JOptionPane.showMessageDialog(null, "Devolução realizada com sucesso.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    """
                    ERRO: Acesso Negado!

                    Seu perfil de usuário
                    não possui permissão para
                    atualizar registros do sistema.
                    """);

        }catch (Exception e) {

            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
    private static void gerarRelatorios(Connection conn) {

        try {

            String[] opcoes = {
                    "Livros Atrasados",
                    "Ranking de Leitura",
                    "Dashboard Financeiro"
            };

            int escolha = JOptionPane.showOptionDialog(null,
                            "Escolha o relatório",
                            "Relatórios",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            opcoes,
                            opcoes[0]);

            RelatorioDAO dao = new RelatorioDAO(conn);

            switch (escolha) {

                case 0:
                    JOptionPane.showMessageDialog(null, dao.livrosAtrasados());
                    break;

                case 1:
                    JOptionPane.showMessageDialog(null, dao.rankingLeitura());
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, dao.dashboardFinanceiro());
                    break;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    """
                    ERRO: Acesso Negado!

                    Seu perfil de usuário
                    não possui permissão para
                    visualizar esses registros no sistema.
                    """);

        }catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}