package teste.curso.maratonajava.javacore.Oexception.exception.test;

import java.io.File;
import java.io.IOException;

public class ExceptionTest02 {
    static void main(String[] args) throws IOException {
        criarNovoArquivo();

    }

    public static void criarNovoArquivo() throws IOException{
        File file = new File("arquivo\\teste.txt");
        try{
            boolean criado = file.createNewFile();
            System.out.println("Arquivo criado "+ criado);
        }catch (IOException e){
            e.printStackTrace();
            throw new RuntimeException("problema na hora de criar arquivo");
        }
    }
}