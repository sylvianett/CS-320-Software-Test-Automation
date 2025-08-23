package contact; 

 

import org.junit.jupiter.api.Test; 

import static org.junit.jupiter.api.Assertions.*; 

 

public class ContactTest { 

 

    @Test 

    public void testValidContact() { 

        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street"); 

        assertEquals("John", contact.getFirstName()); 

    } 

 

    @Test 

    public void testInvalidContactIdTooLong() { 

        assertThrows(IllegalArgumentException.class, () -> { 

            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main Street"); 

        }); 

    } 

 

    @Test 

    public void testInvalidPhone() { 

        assertThrows(IllegalArgumentException.class, () -> { 

            new Contact("002", "Jane", "Doe", "12345", "456 Elm Street"); 

        }); 

    } 

 

    @Test 

    public void testSetters() { 

        Contact contact = new Contact("003", "Amy", "Smith", "1234567890", "789 Oak Ave"); 

        contact.setFirstName("Ann"); 

        assertEquals("Ann", contact.getFirstName()); 

    } 

} 