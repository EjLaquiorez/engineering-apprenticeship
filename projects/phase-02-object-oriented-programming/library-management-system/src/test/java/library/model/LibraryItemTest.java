package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

	@Test
	void borrow_shouldRejectAlreadyBorrowedItem() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
		item.borrow();

		assertThrows(IllegalStateException.class, item::borrow);
	}

	@Test
	void returnItem_shouldMarkItemAsAvailable() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
		item.borrow();

		item.returnItem();

		assertEquals(ItemStatus.AVAILABLE, item.getStatus());
	}

	@Test
	void returnItem_shouldRejectAvailableItem() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		assertThrows(IllegalStateException.class, item::returnItem);
	}

	@Test
	void retire_shouldMarkItemAsRetired() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		item.retire();

		assertEquals(ItemStatus.RETIRED, item.getStatus());
	}

	@Test
	void retire_shouldRejectBorrowedItem() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
		item.borrow();

		assertThrows(IllegalStateException.class, item::retire);
	}

	@Test
	void retire_shouldRejectAlreadyRetiredItem() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
		item.retire();

		assertThrows(IllegalStateException.class, item::retire);
	}

	@Test
	void borrow_shouldRejectRetiredItem() {
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
		item.retire();

		assertThrows(IllegalStateException.class, item::borrow);
	}
}
