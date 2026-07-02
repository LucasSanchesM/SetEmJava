package praticadeset;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class PraticaDeSet {

    public static void main(String[] args) {
        Set<String> listaFrutas = new HashSet<>();
        
        listaFrutas.add("Banana");
        listaFrutas.add("Pera");
        listaFrutas.add("Abacate");
        listaFrutas.add("Abacaxi");
        //O set é uma forma de agrupar elementos diferente do list, aqui "Geralmente" nao há ordem, ele apenas coloca de qualquer jeito o que eu quero
        //Isso me da desempenho em casos em que sequencialidade nao importa
        System.out.println("HashSet Frutas: "+ listaFrutas);
        
        Set<String> listaFrutas2 = new LinkedHashSet<>();
        listaFrutas2.add("Banana");
        listaFrutas2.add("Pera");
        listaFrutas2.add("Abacate");
        listaFrutas2.add("Abacaxi");
        //Nesse caso, utilizando o linkedhashset como padrão ele passa a organizar com base na ordem de inserção dos elementos
        System.out.println("HashSet Frutas: "+ listaFrutas2);
        
        Set<String> listaFrutas3 = new TreeSet<>();
        listaFrutas3.add("Banana");
        listaFrutas3.add("Pera");
        listaFrutas3.add("Abacate");
        listaFrutas3.add("Abacaxi");

    }
    
}
