
package escolaSpring.Escola.teste.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "tb_aluno")
public class Aluno extends Pessoa implements Serializable {

    private String matricula;

    public Aluno(){

        super();
    }

    public Aluno(Long id, String name, String cpf, String dataNascimento, String matricula) {
        super(id, name, cpf, dataNascimento);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
