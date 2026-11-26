package teste.curso.maratonajava.javacore.Oexception.exception.test;

import teste.curso.maratonajava.javacore.Oexception.exception.domain.LoginInvalidoException;

import java.util.Scanner;

public class LoginInvalidoExceptionTest01 {
    static void main(String[] args) {
        try{
            logar();
        }catch (LoginInvalidoException e){
            e.printStackTrace();
        }
    }

    private static void logar() throws LoginInvalidoException {
        Scanner input = new Scanner(System.in);
        String usernomeDB = "goku";
        String senhaDB = "ssj";
        System.out.println("Usuario: ");
        String usernameDigitado = input.nextLine();
        System.out.println("Senha: ");
        String senhasDigitada = input.nextLine();

        if(!usernomeDB.equals(usernameDigitado) || !senhaDB.equals(senhasDigitada)){
            throw new LoginInvalidoException("Usuario ou senha invalido");
        }

        System.out.println("Usuario logado com sucesso");
    }
}
