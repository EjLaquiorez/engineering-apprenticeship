package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LibraryItemTest {
	@Test
	void newItem_shouldBeAvailable() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		assertEquals(ItemStatus.AVAILABLE, item.getStatus());
	}

	@Test
	void borrow_shouldMarkItemAsBorrowed() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		item.borrow();

		assertEquals(ItemStatus.BORROWED, item.getStatus());
	}
}
