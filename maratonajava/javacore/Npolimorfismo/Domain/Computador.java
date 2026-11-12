package teste.curso.maratonajava.javacore.Npolimorfismo.Domain;

public class Computador extends Produto{
    public final static double IMPOSTO = 0.21;
    public Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto do computador");
        return this.valor * IMPOSTO;
    }



}
