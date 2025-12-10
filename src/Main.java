import addressbook.AddressBook;
import addressbook.AddressBookSystem;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AddressBook book=new AddressBook();
        AddressBookSystem bookSystem=new AddressBookSystem();
        Scanner scanner=new Scanner(System.in);
        while(true){
            System.out.println("1.Add a Contact");
            System.out.println("2.Edit a Contact");
            System.out.println("3.Delete a Contact");
            System.out.println("4.Add multiple  Contacts");
            System.out.println("5.Add Address Book");
            System.out.println("Enter choice");
            int choice =scanner.nextInt();

            switch (choice){
                case 1:
                    book.addContact();
                    break;
                case  2:
                    System.out.println("Enter the name to be edited");
                    scanner.nextLine();
                    String name=scanner.nextLine();
                    book.editContact(name);
                    break;

                case 3:
                    System.out.println("Enter the name to be deleted");
                    scanner.nextLine();
                    String name1=scanner.nextLine();
                    book.deleteContact(name1);
                    break;

                case 4:
                    book.addMultipleContacts();
                    break;

                case 5:
                    bookSystem.addAddressBook();
            }
        }
    }
}