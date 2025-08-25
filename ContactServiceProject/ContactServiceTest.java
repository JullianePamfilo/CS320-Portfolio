import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    // Run this before every test to reset a fresh contact service
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact("001", "Alice", "Smith", "1234567890", "123 Main St");
        service.addContact(contact);
    }

    @Test
    public void testAddContactSuccess() {
        Contact newContact = new Contact("002", "Bob", "Jones", "0987654321", "456 Oak St");
        service.addContact(newContact);
        // No assert needed — if no exception is thrown, it's a pass
    }

    @Test
    public void testAddDuplicateContactFails() {
        Contact duplicate = new Contact("001", "Alicia", "S.", "2223334444", "999 5th Ave");
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicate);
        });
    }

    @Test
    public void testDeleteContactSuccess() {
        service.deleteContact("001");
        // Again, no assert needed — if no exception, it passed
    }

    @Test
    public void testDeleteNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999"); // Not added
        });
    }

    @Test
    public void testUpdateFirstNameSuccess() {
        service.updateFirstName("001", "Eve");
        assertEquals("Eve", contact.getFirstName());
    }

    @Test
    public void testUpdateFirstNameFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("001", "NameTooLongHere");
        });
    }

    @Test
    public void testUpdateLastNameSuccess() {
        service.updateLastName("001", "Brown");
        assertEquals("Brown", contact.getLastName());
    }

    @Test
    public void testUpdatePhoneSuccess() {
        service.updatePhone("001", "0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    @Test
    public void testUpdateAddressSuccess() {
        service.updateAddress("001", "789 New Place");
        assertEquals("789 New Place", contact.getAddress());
    }

    @Test
    public void testUpdateNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Ghost");
        });
    }
}
