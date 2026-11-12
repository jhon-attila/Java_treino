package teste.curso.maratonajava.javacore.Oexception.ruintime.test;

public class RuntimeExceptionTest02 {
    static void main(String[] args) {
        System.out.println(divisao(0,1253));
    }
    private static double divisao(int a, int b) {
        //pode ser usado para fazer validação
        if(b == 0 || a == 0){
            throw new IllegalArgumentException("argumento ilegal, não pode ser 0");
        }
        System.out.println("chegou aqui");
        return a/b;
    }
}
