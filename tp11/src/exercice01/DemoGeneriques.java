package exercice01;

import java.util.*;
import java.util.stream.*;

public class DemoGeneriques {

    // Question 2 : méthode générique statique pour retourner le plus petit élément
    public static <T extends Comparable<T>> T min(T a, T b) {
        return a.compareTo(b) <= 0 ? a : b;
    }

    public static void main(String[] args) {
        // Q1 : Stream sur entrySet()
        Map<String, Integer> notes = new HashMap<>();
        notes.put("Aya", 18);
        notes.put("Sara", 15);
        notes.put("Ali", 12);

        System.out.println("---- Q1 : Stream sur Map.entrySet() ----");
        notes.entrySet().stream()
                .forEach(entry -> System.out.println(entry.getKey() + " => " + entry.getValue()));

        // Q2 : Test de la méthode min
        System.out.println("\n---- Q2 : Méthode générique min ----");
        System.out.println("Min(5, 10) = " + min(5, 10));
        System.out.println("Min(3.14, 2.71) = " + min(3.14, 2.71));
        System.out.println("Min(\"Java\", \"Python\") = " + min("Java", "Python"));

        // Q3 : Type brut (à éviter)
        System.out.println("\n---- Q3 : Type brut ----");
        List rawList = new ArrayList(); // Type brut
        rawList.add("Texte");
        rawList.add(123); // pas de vérification de type !
        System.out.println("rawList : " + rawList);

        // Q4 : copyOf crée une liste IMMUTABLE
        System.out.println("\n---- Q4 : List.copyOf ----");
        List<String> noms = Arrays.asList("Aya", "Omar", "Sara");
        List<String> nomsImmuables = List.copyOf(noms);
        System.out.println("Liste immuable : " + nomsImmuables);
        // nomsImmuables.add("Nouveau"); // Erreur si décommenté

        // Q5 : Function<T,R> pour groupBy
        System.out.println("\n---- Q5 : Function<T,R> ----");
        Map<Integer, List<String>> grouped = noms.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Groupement par longueur : " + grouped);

        // Q6 : Enum limitée
        System.out.println("\n---- Q6 : Enum limitée ----");
        printEnum(Day.MONDAY);

        // Q7 : Interdiction des tableaux génériques
        System.out.println("\n---- Q7 : Tableaux génériques interdits ----");
        // List<Integer>[] tableau = new List<Integer>[5]; // INTERDIT
        System.out.println("Les tableaux génériques sont interdits à cause du type erasure.");

        // Q8 : Invariance
        System.out.println("\n---- Q8 : Invariance ----");
        // List<Number> ln = new ArrayList<Integer>(); // Erreur de compilation
        List<? extends Number> ln2 = new ArrayList<Integer>(); // OK
        System.out.println("Invariance contournée par wildcard : <? extends Number>");

        // Q9 : Type Erasure
        System.out.println("\n---- Q9 : Type Erasure ----");
        System.out.println("Le type générique est effacé à l’exécution, il n’existe plus dans le bytecode.");

        // Q10 : Capture implicite du wildcard
        System.out.println("\n---- Q10 : Capture implicite ----");
        List<Integer> li = Arrays.asList(1, 2, 3);
        printList(li);
    }

    // Q6 : Enum pour l’exemple
    enum Day { MONDAY, TUESDAY, WEDNESDAY }

    // Q6 : Méthode générique avec borne sur Enum
    public static <E extends Enum<E>> void printEnum(E e) {
        System.out.println("Enum : " + e.name());
    }

    // Q10 : Méthode d’assistance qui capture un wildcard implicitement
    public static void printList(List<?> list) {
        for (Object o : list)
            System.out.println("Élément : " + o);
    }
}
