public class Contact {

    // This ID is required and permanent — it can never be changed after creation
    private final String contactId;

    // These fields are allowed to change, but they must follow rules
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // Constructor: This is how we create a new Contact object
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        // Validate all input before assigning
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Contact ID must not be null and must be 10 characters or less.");
        }

        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("First name must not be null and must be 10 characters or less.");
        }

        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Last name must not be null and must be 10 characters or less.");
        }

        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Phone number must not be null and must be exactly 10 digits.");
        }

        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Address must not be null and must be 30 characters or less.");
        }

        // If everything passes, store the data
        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // This is the only way to see the contactId (we can't change it)
    public String getContactId() {
        return contactId;
    }

    // First name can be updated, but it must follow the same rules
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("First name must not be null and must be 10 characters or less.");
        }
        this.firstName = firstName;
    }

    // Last name rules and update
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Last name must not be null and must be 10 characters or less.");
        }
        this.lastName = lastName;
    }

    // Phone number: must be exactly 10 digits
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Phone number must not be null and must be exactly 10 digits.");
        }
        this.phone = phone;
    }

    // Address can change, but must not be too long
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Address must not be null and must be 30 characters or less.");
        }
        this.address = address;
    }
}
