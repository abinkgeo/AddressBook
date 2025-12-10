package addressbook;

import java.util.HashMap;
import java.util.Scanner;

public class AddressBookSystem {

    HashMap<String,AddressBook> books=new HashMap<>();

    Scanner scanner=new Scanner(System.in);
    public void  addAddressBook(){
        System.out.println("Enter the address book name");

       String  name=scanner.nextLine();

       books.put(name,new AddressBook());
        System.out.println("Address Book Created: "+name);
    }


}
