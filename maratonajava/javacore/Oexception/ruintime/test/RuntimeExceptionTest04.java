package teste.curso.maratonajava.javacore.Oexception.ruintime.test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class RuntimeExceptionTest04 {
    static void main(String[] args) {
        try{
            throw new RuntimeException();
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Dentro do ArrayIndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("dentro do IndexOutOfBoundsException");
        }catch (IllegalArgumentException e){
            System.out.println("dentro do IllegalArgumentException");
        }catch (ArithmeticException e ){
            System.out.println("dentro do ArithmeticException");
        }catch (RuntimeException e) {
            System.out.println("dentro da RuntimeException");
        }

        try{
            talvezLanceException();
        }catch( SQLException | FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    private static void talvezLanceException() throws SQLException, FileNotFoundException{

    }

}
