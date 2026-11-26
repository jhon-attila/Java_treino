package teste.curso.maratonajava.javacore.Oexception.exception.test;

import teste.curso.maratonajava.javacore.Oexception.exception.domain.Funcionario;
import teste.curso.maratonajava.javacore.Oexception.exception.domain.LoginInvalidoException;
import teste.curso.maratonajava.javacore.Oexception.exception.domain.Pessoa;

public class SobrescritaComExceptionTest01 {
    static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        Funcionario func = new Funcionario();

        try {
            func.salvar();
        } catch (LoginInvalidoException e) {
            throw new RuntimeException(e);
        }
    }
}
