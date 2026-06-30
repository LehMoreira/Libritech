package fase2.libritech.entities;

import fase2.libritech.entities.enums.Role;

public class Aluno extends Usuario {
	private String tipo;

    public Aluno() {
        this.tipo = Role.ALUNO.name();
    }
    @Override
    public int getDiasPrazoEmprestimo() {
        return 7;
    }  
    @Override
    public String getTipo() {
        return tipo;
    }
    
    
}