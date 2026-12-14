package contactService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContactServiceTest {
	private ContactService service;
	
	@BeforeEach
	public void setUp() {
		service = new ContactService();
	}
	
	// Test for successfully adding a contact
	@Test
	public void testAddContactSuccess() {
		Contact contact = new Contact("ID224", "Billy", "Bobs", "1234567890", "222 Park Street");
		service.addContact(contact);
		assertNotNull(service);
	}
	
	// Test for attempting to add a contact that already exists
	@Test
	public void testAddContactFailure() {
		Contact contact1 = new Contact("ID224", "Billy", "Bobs", "1234567890", "222 Park Street");
		service.addContact(contact1);
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(contact1);  // Attempting to add the same contact again
		});
	}
	
	
	// Test for successfully deleting a contact
	@Test
	public void testDeleteContact() {
		Contact contact = new Contact("ID1234", "Billy", "Bob", "1234567890", "122 Park Street");
		service.addContact(contact);
		service.deleteContact("ID1234");
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("ID1234");  // Attempting to delete a contact that does not exist
		});
	}
	
	// Test for successfully updating a contact
	@Test
	public void testUpdateContact() {
		Contact contact = new Contact("ID234", "Bob", "Billy", "0987654321", "421 Park Street");
		service.addContact(contact);
		service.updateContact("ID234", "Billy", "Bob", "1234567890", "241 Park Ave");
		assertEquals("Billy", contact.getFirstName());
		assertEquals("Bob", contact.getLastName());
		assertEquals("1234567890", contact.getPhone());
		assertEquals("241 Park Ave", contact.getAddress());
	}
	
}
