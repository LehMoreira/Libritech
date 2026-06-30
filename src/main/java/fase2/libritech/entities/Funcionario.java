package fase2.libritech.entities;

import fase2.libritech.entities.enums.Role;

public class Funcionario extends Usuario {
	private Role tipo;

	public Funcionario(Role tipo) {
        this.tipo = tipo;
    }
    @Override
    public int getDiasPrazoEmprestimo() {
        return 14;
    }

	@Override
	public String getTipo() {
		return tipo.name();
	}
}