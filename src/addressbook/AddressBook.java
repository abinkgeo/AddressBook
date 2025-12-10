package addressbook;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddressBook {


    List<Contact> contacts=new ArrayList<Contact>();
    Scanner scanner=new Scanner(System.in);

  public   void addContact(){

    System.out.println("Enter First Name");
    String firstName=scanner.nextLine();

    System.out.println("Enter Last Name");
    String lastName=scanner.nextLine();

    System.out.println("Enter Address");
    String address=scanner.nextLine();

    System.out.println("Enter City");
    String city=scanner.nextLine();

    System.out.println("Enter State");
    String state=scanner.nextLine();

    System.out.println("Enter zip code");
    int  zip=scanner.nextInt();

    System.out.println("Enter Phone number");
    int  phoneNumber=scanner.nextInt();

    scanner.nextLine();
    System.out.println("Enter email");
    String email=scanner.nextLine();


    Contact c= new Contact(firstName,lastName,address,city,state,zip,phoneNumber,email);

    contacts.add(c);
    System.out.println("Contact added Successfully");
    }


    public  void editContact(String name){
        for(Contact c:contacts){
            if(c.getFirstName().equalsIgnoreCase(name)){
                System.out.println("Enter new First Name");
                String firstName=scanner.nextLine();
                c.setFirstName(firstName);

                System.out.println("Enter new last Name");
                String lastName=scanner.nextLine();
                c.setLastName(lastName);

                System.out.println("Enter new address");
                String address=scanner.nextLine();
                c.setAddress(address);

                System.out.println("Enter new city");
                String city=scanner.nextLine();
                c.setCity(city);

                System.out.println("Enter new state");
                String state=scanner.nextLine();
                c.setState(state);

                System.out.println("Enter new zip code");
                int  zip=scanner.nextInt();
                c.setZip(zip);

                System.out.println("Enter new Phone number");
                int  phoneNumber=scanner.nextInt();
                c.setPhoneNumber(phoneNumber);

                scanner.nextLine();
                System.out.println("Enter new email");
                String email=scanner.nextLine();
                c.setEmail(email);

                System.out.println("Contact Updated");
                return;
            }
            System.out.println("Contact not found");
        }
    }

    public   void deleteContact(String name){

        for(Contact c : contacts){
            if(c.getFirstName().equals(name)){
                contacts.remove(c);

                System.out.println("Contact removed Successfully");
                return;
            }
            System.out.println("Contact not found.");
        }

    }
    public   void  addMultipleContacts(){
        System.out.println("How many contacts to add ?");
        int count=scanner.nextInt();
        scanner.nextLine();

        for(int i=1;i<=count;i++){
            System.out.println("Enter details for contact "+i);
            addContact();
        }
    }



}

