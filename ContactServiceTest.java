package contact; 

 

import org.junit.jupiter.api.Test; 

import static org.junit.jupiter.api.Assertions.*; 

 

public class ContactServiceTest { 

 

    @Test 

    public void testAddContact() { 

        ContactService service = new ContactService(); 

        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street"); 

        service.addContact(contact); 

        assertEquals(1, service.getAllContacts().size()); 

    } 

 

    @Test 

    public void testAddDuplicateContactId() { 

        ContactService service = new ContactService(); 

        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street")); 

        assertThrows(IllegalArgumentException.class, () -> { 

            service.addContact(new Contact("001", "Jane", "Smith", "0987654321", "456 Oak Street")); 

        }); 

    } 

 

    @Test 

    public void testDeleteContact() { 

        ContactService service = new ContactService(); 

        service.addContact(new Contact("002", "Tom", "Jones", "1234567890", "789 Pine Road")); 

        service.deleteContact("002"); 

        assertEquals(0, service.getAllContacts().size()); 

    } 

 

    @Test 

    public void testUpdateFields() { 

        ContactService service = new ContactService(); 

        Contact contact = new Contact("003", "Alice", "Brown", "1234567890", "123 Main Street"); 

        service.addContact(contact); 

        service.updateFirstName("003", "Alyssa"); 

        service.updateLastName("003", "Black"); 

        service.updatePhone("003", "0987654321"); 

        service.updateAddress("003", "987 Birch Lane"); 

 

        Contact updated = service.getAllContacts().get(0); 

        assertEquals("Alyssa", updated.getFirstName()); 

        assertEquals("Black", updated.getLastName()); 

        assertEquals("0987654321", updated.getPhone()); 

        assertEquals("987 Birch Lane", updated.getAddress()); 

    } 

} 	