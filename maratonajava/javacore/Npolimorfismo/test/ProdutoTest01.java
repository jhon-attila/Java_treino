package teste.curso.maratonajava.javacore.Npolimorfismo.test;

import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Computador;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Tomate;
import teste.curso.maratonajava.javacore.Npolimorfismo.Service.CalculadoraImposto;

public class ProdutoTest01 {
    static void main(String[] args) {
        Computador comp = new Computador("ENIAC", 111000);
        Tomate tomate = new Tomate("Cereja", 10);
        CalculadoraImposto.CalcularImposto(comp);
        System.out.println("-------------------------------");
        CalculadoraImposto.CalcularImposto(tomate);

    }
}
