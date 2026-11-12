package teste.curso.maratonajava.javacore.Npolimorfismo.test;

import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Computador;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Produto;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Tomate;

public class ProdutoTest02 {
    static void main(String[] args) {
        Produto produto = new Computador("Ryzen 9", 5500);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());

        System.out.println("--------------------------");

        Produto produto2 = new Tomate("tomate", 5);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());
    }
}
