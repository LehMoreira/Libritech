package fase2.libritech.menu;

import java.sql.Connection;

import javax.swing.JOptionPane;

import fase2.libritech.dao.EmprestimoDAO;
import fase2.libritech.dao.RelatorioDAO;

public class MenuAluno {

    public static void exibir(Connection conn) {

        int opcao;

        do {

            String menu =
                    """
                    1 - Consultar Acervo
                    2 - Meus Empréstimos
                    3 - Sair
                    """;

            opcao = Integer.parseInt(
                    JOptionPane.showInputDialog(menu));

            switch (opcao) {

                case 1:
                    consultarAcervo(conn);
                    break;

                case 2:
                    meusEmprestimos(conn);
                    break;
            }

        } while (opcao != 3);
    }

    private static void consultarAcervo(Connection conn) {

        try {

            RelatorioDAO dao = new RelatorioDAO(conn);

            JOptionPane.showMessageDialog(null, dao.consultarAcervo());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private static void meusEmprestimos(Connection conn) {

        try {

            String id = JOptionPane.showInputDialog("Informe seu ID:");

            EmprestimoDAO dao = new EmprestimoDAO(conn);

            JOptionPane.showMessageDialog(null, dao.listarEmprestimosUsuario(Integer.parseInt(id)));

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
