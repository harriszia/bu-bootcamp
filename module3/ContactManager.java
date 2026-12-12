import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact> contacts = new HashMap<>(); 
 
        // Step 4: add contacts here 
        contacts.put("ada", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("alan", new Contact("Alan Turing", "+1 193 600 1954"));
        contacts.put("grace", new Contact("Grace Hopper", "+1 194 700 6684"));
        contacts.put("carl", new Contact("Carl Gauss", "+1 177 750 5099"));
        contacts.put("david", new Contact("David Blackwell", "+1 195 726 5022"));
        // Step 5: look up a contact 
        Contact lookup = contacts.get("ada");
        lookup = contacts.get("plank");
        if(lookup == null){
            System.out.println("Contact not found");
        }else {
            System.out.println(lookup);
        }
        
 
        // Step 6: print sorted list 
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("=== All Contacts ===");
        for( Contact contact : sorted){
            System.out.println(contact);
        }
     } 
}