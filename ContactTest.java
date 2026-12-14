package contactService;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContactTest {
	// Test for successful contact creation
	@Test
	public void testContactCreationSuccess() {
		Contact contact = new Contact("ID22", "Billy", "Bob", "1234567890", "111 Park Street");
		assertNotNull(contact);
	}
	
	// Test for null contactId in contact creation
	@Test
	public void testContactCreationFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "Billy", "Bob", "1234567890", "11 Park Street");
		});
	}
	
	// Test for contactId longer than 10 characters in contact creation
	@Test
	public void testLongIdFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890123", "Billy", "Bob", "1234567890", "111 Park Street");
		});
	}
	
	// Test for setting invalid firstName
	@Test
	public void testSetFirstNameFailure() {
		Contact contact = new Contact("ID2244", "Billy", "Bob", "1234567890", "111 Park Street");
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName(null);
		});
	}
	
	// Test for firstName longer than 10 characters in contact creation
	@Test
	public void testLongFirstNameFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID123", "Toolongofanameforthisfield", "Bill", "1234567890", "211 Park Street");
		});
	}
	
	// Test for lastName longer than 10 characters in contact creation
	@Test
	public void testLongLastNameFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID13", "Bill", "Toolongofanameforthisfield", "1234567890", "211 Park Street");
		});
	}
	
	// Test for last name being null in contact creation
	@Test
	public void testNullLastNameFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID332", "Billy", null, "1234567890", "11 Park Street");
		});
	}
	
	// Test for phone string not exactly 10 digits
	@Test
	public void testLongPhoneFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID166", "Bill", "Billers", "12345678901234556", "21 Park Street");
		});
	}
	
	// Test for phone string being null
	@Test
	public void testNullPhoneFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID344", "Billy", "Bob", null, "11 Park Street");
		});
	}
	
	// Test for address longer than 30 characters
	@Test
	public void testLongPhoneFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID166", "Bill", "Billers", "1234567890", "This is a test to see if the address being longer than 30 characters throws exception");
		});
	}
	
	// Test for address being null
	@Test
	public void testContactCreationFailure() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID3456", "Billy", "Bob", "1234567890", null);
		});
	}
}
