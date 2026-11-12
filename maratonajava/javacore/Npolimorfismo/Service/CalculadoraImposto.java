package teste.curso.maratonajava.javacore.Npolimorfismo.Service;

import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Computador;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Produto;
import teste.curso.maratonajava.javacore.Npolimorfismo.Domain.Tomate;

public class CalculadoraImposto {
    public static void CalcularImposto(Produto produto){
        System.out.println("Relatorio de imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto "+ produto.getNome());
        System.out.println("preço "+ produto.getValor());
        System.out.println("Impsoto "+ imposto);
        if(produto instanceof Tomate){
            Tomate tomate = (Tomate) produto;
            System.out.println(tomate.getDataValidade());
        }

    }

}
