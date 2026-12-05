package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class BorrowingTransactionTest {

	@Test
	void newTransaction_shouldBeActive() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 1);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);

		assertTrue(transaction.isActive());
	}

	@Test
	void newTransaction_shouldHaveNullReturnDate() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 1);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);

		assertNull(transaction.getReturnDate());
	}

	@Test
	void recordReturn_shouldCompleteTransaction() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 1);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);
		LocalDate returnDate = LocalDate.of(2026, 1, 20);

		transaction.recordReturn(returnDate);

		assertEquals(returnDate, transaction.getReturnDate());
		assertFalse(transaction.isActive());
	}

	@Test
	void recordReturn_shouldRejectNullDate() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 1);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);

		assertThrows(IllegalArgumentException.class,
				() -> transaction.recordReturn(null));
	}

	@Test
	void recordReturn_shouldRejectDateBeforeBorrowDate() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 10);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);
		LocalDate returnDate = LocalDate.of(2026, 1, 9);

		assertThrows(IllegalArgumentException.class,
				() -> transaction.recordReturn(returnDate));
	}

	@Test
	void recordReturn_shouldRejectSecondReturn() {
		Member member = new Member(1, "John");
		LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

		LocalDate borrowDate = LocalDate.of(2026, 1, 10);
		LocalDate dueDate = LocalDate.of(2026, 1, 15);

		BorrowingTransaction transaction = new BorrowingTransaction(
				"T001", member, item, borrowDate, dueDate);
		LocalDate firstReturnDate = LocalDate.of(2026, 1, 20);
		LocalDate secondReturnDate = LocalDate.of(2026, 1, 21);

		transaction.recordReturn(firstReturnDate);

		assertThrows(IllegalStateException.class,
				() -> transaction.recordReturn(secondReturnDate));
	}
}

