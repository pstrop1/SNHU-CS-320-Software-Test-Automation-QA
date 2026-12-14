package contactService;

public class Contact {
	// Class variables
	private final String contactId; // Unique identifier, immutable
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Constructor to initialize the contact object
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		// Throw exception if contactId is null or longer than 10 characters
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid Contact ID!");
		}
		
		// Throw exception if firstName is null or longer than 10 characters
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name!");
		}
		
		// Throw exception if lastName is null or longer than 10 characters
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name!");
		}
		
		// Throw exception if phone is null or not exactly 10 characters in length
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone Number!");
		}
		
		// Throw exception if address is null or longer than 30 characters
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address!");
		}
		
		this.contactId = contactId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	// Getter Methods
	public String getContactId() {
		return contactId;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	// Setter Methods
	// No setter method for contactId since it cannot be updated
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name!");
		}
		
		this.firstName = firstName;
	}
	
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name!");
		}
		
		this.lastName = lastName;
	}
	
	public void setPhone(String phone) {
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone Number!");
		}
		
		this.phone = phone;
	}
	
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address!");
		}
		
		this.address = address;
	}
}
