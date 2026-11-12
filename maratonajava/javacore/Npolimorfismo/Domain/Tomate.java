package teste.curso.maratonajava.javacore.Npolimorfismo.Domain;

import java.sql.SQLOutput;

public class Tomate extends Produto{
    public final static double IMPOSTO = 0.6;
    private String dataValidade;

    public Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando imposto do tomate");
        return this.valor * IMPOSTO;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }
}
