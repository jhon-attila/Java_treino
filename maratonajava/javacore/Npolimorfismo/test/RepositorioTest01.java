package teste.curso.maratonajava.javacore.Npolimorfismo.test;

import teste.curso.maratonajava.javacore.Npolimorfismo.Service.RepositorioArquivo;
import teste.curso.maratonajava.javacore.Npolimorfismo.Service.RepositorioBancoDeDados;
import teste.curso.maratonajava.javacore.Npolimorfismo.Service.RepositorioMemoria;
import teste.curso.maratonajava.javacore.Npolimorfismo.repositorio.Repositorio;

import java.util.ArrayList;
import java.util.List;

public class RepositorioTest01 {
    static void main(String[] args) {
        Repositorio repositorio = new RepositorioMemoria();
        repositorio.salvar();
        List<String> list = new ArrayList<>();
        list.add("Goku");
        list.add("Vegeta");
        list.add("Picolo");
    }
}
