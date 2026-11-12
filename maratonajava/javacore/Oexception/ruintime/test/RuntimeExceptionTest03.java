package teste.curso.maratonajava.javacore.Oexception.ruintime.test;

public class RuntimeExceptionTest03 {
    static void main(String[] args) {
        abreConexao();
        System.out.println("----------------------");
        abreConexao2();
    }

    private static String abreConexao() {
        try {
            System.out.println("Abrindo arquivo");
            System.out.println("Escrevendo dados no arquivo...");
            return "Conexao aberta";
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("Fechando recurso liberadp pelo SO");
        }
        return null;
    }
    private static void abreConexao2() {
        try {
            System.out.println("Abrindo arquivo");
            System.out.println("Escrevendo dados no arquivo...");
            throw new RuntimeException();

        } finally {
            System.out.println("Fechando recurso liberadp pelo SO");
        }

    }
}
