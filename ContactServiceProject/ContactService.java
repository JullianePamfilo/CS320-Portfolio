import java.util.ArrayList;

public class ContactService {

    // We'll use an ArrayList to store contact objects in memory
    private ArrayList<Contact> contacts = new ArrayList<>();

    // Add a new contact if its ID is unique
    public void addContact(Contact newContact) {
        for (Contact c : contacts) {
            if (c.getContactId().equals(newContact.getContactId())) {
                throw new IllegalArgumentException("Contact ID already exists.");
            }
        }
        contacts.add(newContact); // If unique, add it
    }

    // Delete a contact by ID
    public void deleteContact(String contactId) {
        boolean removed = contacts.removeIf(c -> c.getContactId().equals(contactId));
        if (!removed) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
    }

    // Update first name by ID
    public void updateFirstName(String contactId, String newFirstName) {
        Contact contact = findContactById(contactId);
        contact.setFirstName(newFirstName);
    }

    // Update last name by ID
    public void updateLastName(String contactId, String newLastName) {
        Contact contact = findContactById(contactId);
        contact.setLastName(newLastName);
    }

    // Update phone number by ID
    public void updatePhone(String contactId, String newPhone) {
        Contact contact = findContactById(contactId);
        contact.setPhone(newPhone);
    }

    // Update address by ID
    public void updateAddress(String contactId, String newAddress) {
        Contact contact = findContactById(contactId);
        contact.setAddress(newAddress);
    }

    // Helper method to find a contact by ID
    private Contact findContactById(String contactId) {
        for (Contact c : contacts) {
            if (c.getContactId().equals(contactId)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Contact ID not found.");
    }
}

