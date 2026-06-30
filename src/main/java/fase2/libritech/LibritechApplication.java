package fase2.libritech;

import java.sql.Connection;

import javax.swing.JOptionPane;

import fase2.libritech.entities.Conexao;
import fase2.libritech.menu.MenuAluno;
import fase2.libritech.menu.MenuFuncionario;

public class LibritechApplication {

	public static void main(String[] args) {
		 while (true) {

	            String[] opcoes = {
	                    "Funcionário",
	                    "Aluno",
	                    "Sair"
	            };

	            int escolha = JOptionPane.showOptionDialog(
	                    null,
	                    "Qual é o seu perfil de acesso?",
	                    "LibriTech",
	                    JOptionPane.DEFAULT_OPTION,
	                    JOptionPane.QUESTION_MESSAGE,
	                    null,
	                    opcoes,
	                    opcoes[0]);

	            if (escolha == 2 || escolha == -1) {
	                System.exit(0);
	            }

	            String usuarioBanco = JOptionPane.showInputDialog("Usuário do Banco:");

	            String senhaBanco = JOptionPane.showInputDialog("Senha:");

	            Connection conn = Conexao.getConexao(usuarioBanco,senhaBanco);

	            if (conn == null) {

	                JOptionPane.showMessageDialog(
	                        null,
	                        "Usuário ou senha inválidos.");

	                continue;
	            }

	            try {

	            	switch (escolha) {

	                case 0:
	                    MenuFuncionario.exibir(conn);
	                    break;

	                case 1:
	                    MenuAluno.exibir(conn);
	                    break;
	            }

	            } catch (Exception e) {

	                JOptionPane.showMessageDialog(
	                        null,
	                        e.getMessage());
	            }
	        }
	}

}
