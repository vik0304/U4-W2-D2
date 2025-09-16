package entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class ContactList {
    private String name;
    private String number;
    private Map<String, String> contacts;

    public ContactList (String name, String number){
        this.name=name;
        this.number=number;
        contacts = new HashMap<>();
    }

    public void addContact (String name, String number){
        contacts.put(name, number);
    }

    public void removeContact (String name){
        contacts.remove(name);
    }

    public void findContactName (String number){
        for (Map.Entry<String, String> contact : contacts.entrySet()){
            if(Objects.equals(number, contact.getValue())){
                System.out.println("Il proprietario del numero di telefono è " + contact.getKey());
            };
        }
    }

    public void findContactNumber(String name){
        System.out.println(contacts.get(name));
    }

    public void printContacts (){
        Set<String> contactsKeys = contacts.keySet();
        for (String key : contactsKeys){
            System.out.println("Chiave " + key + " e valore " + contacts.get(key));
        }
    }

//    public Map<String, String> getContacts() {
//        return contacts;
//    }
}
