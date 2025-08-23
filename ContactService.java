package contact; 

 

import java.util.ArrayList; 

import java.util.List; 

 

public class ContactService { 

    private List<Contact> contactList = new ArrayList<>(); 

 

    public void addContact(Contact contact) { 

        for (Contact c : contactList) { 

            if (c.getContactId().equals(contact.getContactId())) { 

                throw new IllegalArgumentException("Contact ID must be unique."); 

            } 

        } 

        contactList.add(contact); 

    } 

 

    public void deleteContact(String contactId) { 

        contactList.removeIf(contact -> contact.getContactId().equals(contactId)); 

    } 

 

    public void updateFirstName(String contactId, String firstName) { 

        findContact(contactId).setFirstName(firstName); 

    } 

 

    public void updateLastName(String contactId, String lastName) { 

        findContact(contactId).setLastName(lastName); 

    } 

 

    public void updatePhone(String contactId, String phone) { 

        findContact(contactId).setPhone(phone); 

    } 

 

    public void updateAddress(String contactId, String address) { 

        findContact(contactId).setAddress(address); 

    } 

 

    private Contact findContact(String contactId) { 

        return contactList.stream() 

                .filter(c -> c.getContactId().equals(contactId)) 

                .findFirst() 

                .orElseThrow(() -> new IllegalArgumentException("Contact not found.")); 

    } 

 

    public List<Contact> getAllContacts() { 

        return contactList; 

    } 

} 