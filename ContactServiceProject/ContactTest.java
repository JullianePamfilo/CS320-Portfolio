import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    // Test that a valid contact is created successfully
    @Test
    public void testValidContactCreation() {
        Contact contact = new Contact("001", "Alice", "Smith", "1234567890", "123 Main St");
        assertEquals("001", contact.getContactId());
        assertEquals("Alice", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Test that null or too-long contactId throws error
    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Alice", "Smith", "1234567890", "123 Main St");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Alice", "Smith", "1234567890", "123 Main St"); // 11 chars
        });
    }

    // Test invalid first name: null or too long
    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("002", null, "Smith", "1234567890", "123 Main St");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("002", "Alexanderrr", "Smith", "1234567890", "123 Main St");
        });
    }

    // Test invalid last name: null or too long
    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("003", "Alice", null, "1234567890", "123 Main St");
        });

        // Now using a name with 13 characters, which will correctly throw an error
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("003", "Alice", "JohnsonSmith", "1234567890", "123 Main St");
        });
    }

    // Test invalid phone: null or not exactly 10 digits
    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("004", "Alice", "Smith", null, "123 Main St");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("004", "Alice", "Smith", "123", "123 Main St");
        });
    }

    // Test invalid address: null or too long
    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("005", "Alice", "Smith", "1234567890", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("005", "Alice", "Smith", "1234567890", "This address is definitely longer than thirty characters");
        });
    }

    // Test updating values with invalid input (should throw)
    @Test
    public void testUpdateWithInvalidValues() {
        Contact contact = new Contact("006", "Bob", "Lee", "1112223333", "1 Short Rd");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("NameTooLongHere");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("1234");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("This address is longer than 30 characters so it fails");
        });
    }
}
