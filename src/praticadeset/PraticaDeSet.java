package praticadeset;

import java.util.HashSet;
import java.util.Set;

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
        
    }
    
}
