import java.util.*;

class ContactManager {
    private HashMap<String, String> contacts;

    public ContactManager() {
        contacts = new HashMap<>();
    }

    public void addContact(String name, String number) {
        contacts.put(name, number);
        System.out.println("Contact added successfully!");
    }

    public void updateContact(String name, String newNumber) {
        if (contacts.containsKey(name)) {
            contacts.put(name, newNumber);
            System.out.println("Contact updated successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    public void searchContact(String name) {
        if (contacts.containsKey(name)) {
            System.out.println("Name: " + name);
            System.out.println("Mobile: " + contacts.get(name));
        } else {
            System.out.println("Contact not found!");
        }
    }

    public void deleteContact(String name) {
        if (contacts.containsKey(name)) {
            contacts.remove(name);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    public void viewAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            System.out.println("---- Saved Contacts ----");
            for (String name : contacts.keySet()) {
                System.out.println(name + " : " + contacts.get(name));
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager cm = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact Manager ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Update Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. View All Contacts");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter number: ");
                    String number = sc.nextLine();
                    cm.addContact(name, number);
                    break;

                case 2:
                    System.out.print("Enter name to update: ");
                    String updateName = sc.nextLine();
                    System.out.print("Enter new number: ");
                    String newNum = sc.nextLine();
                    cm.updateContact(updateName, newNum);
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String search = sc.nextLine();
                    cm.searchContact(search);
                    break;

                case 4:
                    System.out.print("Enter name to delete: ");
                    String del = sc.nextLine();
                    cm.deleteContact(del);
                    break;

                case 5:
                    cm.viewAllContacts();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
