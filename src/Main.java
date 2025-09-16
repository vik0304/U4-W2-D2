import entities.ContactList;

import java.util.*;

public class Main {
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args){
        insertStrings();
        insertNumbers();
        s.close();

//        terzo esercizio

        ContactList a1 = new ContactList("Viktor", "3933334444");
        a1.addContact("Aldo", "1234567890");
        a1.addContact("Giovanni", "1234567809");
        a1.addContact("Giacomo", "1234567089");
        a1.printContacts();
        a1.removeContact("Aldo");
        a1.printContacts();
        a1.findContactNumber("Giovanni");
        a1.findContactName("1234567809");
    }

//        primo esercizio
    public static void insertStrings(){
        Set<String> elementsSet = new HashSet<>();
        List<String> duplicates = new ArrayList<>();
        System.out.println("Indicare il numero di elementi da inserire:");
        int n= Integer.parseInt(s.nextLine());
        for (int i=0; i<n; i++){
            System.out.println("Inserisci l'elemento:");
            String element= s.nextLine();
            if (!elementsSet.add(element)){
                duplicates.add(element);
            }
        }
        System.out.println("Hai inserito " + elementsSet.size() + " parole che sono: " + elementsSet);
        System.out.println("Hai inserito questi duplicati "+ duplicates);
    }
//    secondo esercizio
    public static void insertNumbers(){
        List<Integer> numbers = new ArrayList<>();
        System.out.println("Indicare il numero di elementi da inserire:");
        int n= Integer.parseInt(s.nextLine());
        for(int i=0; i<n; i++){
            numbers.add((int)(Math.random() *(100)));
        }
        Collections.sort(numbers);
        System.out.println(numbers);
        numbersMirror(numbers);
        System.out.println(numbers);
        System.out.println("Inserire true se si vogliono vedere i numeri di indice pari, false per quelli in indice dispari");
        boolean bool = Boolean.parseBoolean(s.nextLine());
        numbersBooleanPrint(numbers, bool);
    }

    public static void numbersMirror(List<Integer> numbers){
        List<Integer> numbersDown = new ArrayList<>(numbers);
        numbersDown.sort(Comparator.reverseOrder());
        numbers.addAll(numbersDown);
    }

    public static void numbersBooleanPrint(List<Integer> numbers, boolean bool){
        for (int i=0; i<numbers.size();i++){
            if (bool && i%2==0){
                System.out.print(numbers.get(i));
            } else if (!bool && i%2==1){
                System.out.print(numbers.get(i));
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
