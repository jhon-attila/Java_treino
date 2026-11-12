package teste.curso.maratonajava.javacore.Npolimorfismo.test;

import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Computador;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Produto;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Tomate;
import teste.curso.maratonajava.javacore.Npolimorfismo.Service.CalculadoraImposto;

public class ProdutoTest03 {
    static void main(String[] args) {
        Produto produto = new Computador("Ryzen 9", 5500);


        System.out.println("--------------------------");

        Tomate tomate = new Tomate("tomate", 5);
        tomate.setDataValidade("11/12/2028");
        CalculadoraImposto.CalcularImposto(tomate);
        System.out.println("--------------------------");
        CalculadoraImposto.CalcularImposto(produto);

    }
}
