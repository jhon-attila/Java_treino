package teste.curso.maratonajava.javacore.Oexception.exception.domain;

import java.io.IOException;

public class Funcionario extends Pessoa{
    public void salvar() throws LoginInvalidoException {
        System.out.println("Salvando funcionario");
    }
}
