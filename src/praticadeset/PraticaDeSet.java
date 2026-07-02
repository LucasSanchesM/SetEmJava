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
        listaFrutas.add("Banana");
        //O set é uma forma de agrupar elementos diferente do list, aqui "Geralmente" nao há ordem, ele apenas coloca de qualquer jeito o que eu quero
        //Isso me da desempenho em casos em que sequencialidade nao importa, alem disso o set ignora elementos repetidos
        System.out.println("HashSet Frutas: "+ listaFrutas);
        
        Set<String> listaFrutas2 = new LinkedHashSet<>();
        listaFrutas2.add("Banana");
        listaFrutas2.add("Pera");
        listaFrutas2.add("Abacate");
        listaFrutas2.add("Abacaxi");
        //Nesse caso, utilizando o linkedhashset como padrão ele passa a organizar com base na ordem de inserção dos elementos
        System.out.println("LinkedHashSet Frutas: "+ listaFrutas2);
        
        Set<String> listaFrutas3 = new TreeSet<>();
        listaFrutas3.add("Banana");
        listaFrutas3.add("Pera");
        listaFrutas3.add("Abacate");
        listaFrutas3.add("Abacaxi");
        //NEsse caso, utilizando o treeset como padrão ele passa a organizar em ordem alfabetica
        System.out.println("TreeSet Frutas: "+ listaFrutas3);
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //comportamento com numeros, um detalhe importante é que o set é projetado para lidar com objetos, por isso dipos primitivos como int, double ou char
        //nao funcionando, em caso de duvida se o tipo é primitivo ou nao, basta verificar a primeira letras, pois tipos primitivos começam com letra minuscula
        Set<Integer> numeros = new HashSet<>();
        numeros.add(80);
        numeros.add(10);
        numeros.add(50);
        numeros.add(99);
        System.out.println("\n\nHashSet numeros: "+ numeros);
        
        Set<Integer> numeros2 = new LinkedHashSet<>();
        numeros2.add(80);
        numeros2.add(10);
        numeros2.add(50);
        numeros2.add(99);
        System.out.println("LinkedHashSet numeros: "+ numeros2);
        
        Set<Integer> numeros3 = new TreeSet<>();
        numeros3.add(80);
        numeros3.add(10);
        numeros3.add(50);
        numeros3.add(99);
        System.out.println("TreeSet numeros: "+ numeros3);
        
    }
    
}
