package library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

import org.junit.jupiter.api.Test;

import library.model.BorrowingTransaction;
import library.model.ItemType;
import library.model.LibraryItem;
import library.model.Member;

class LateFeeCalculatorTest {

	private static final double DAILY_RATE = 5.0;

	@Test
	void completedTransactionReturnedOnDueDateHasNoFee() {
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));
		transaction.recordReturn(LocalDate.of(2026, 1, 10));

		assertEquals(0.0, new LateFeeCalculator().calculateLateFee(transaction), 0.001);
	}

	@Test
	void completedTransactionReturnedBeforeDueDateHasNoFee() {
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));
		transaction.recordReturn(LocalDate.of(2026, 1, 8));

		assertEquals(0.0, new LateFeeCalculator().calculateLateFee(transaction), 0.001);
	}

	@Test
	void completedTransactionChargedForThreeOverdueDays() {
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));
		transaction.recordReturn(LocalDate.of(2026, 1, 13));

		assertEquals(3 * DAILY_RATE, new LateFeeCalculator().calculateLateFee(transaction), 0.001);
	}

	@Test
	void activeTransactionUsesFixedCurrentDateForOverdueDays() {
		LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 15));
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));

		assertEquals(5 * DAILY_RATE, calculator.calculateLateFee(transaction), 0.001);
	}

	@Test
	void activeTransactionOnDueDateHasNoFee() {
		LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 10));
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));

		assertEquals(0.0, calculator.calculateLateFee(transaction), 0.001);
	}

	@Test
	void activeTransactionNotYetOverdueHasNoFee() {
		LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 15));
		BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 20));

		assertEquals(0.0, calculator.calculateLateFee(transaction), 0.001);
	}

	@Test
	void constructorRejectsNullClock() {
		assertThrows(NullPointerException.class, () -> {
			new LateFeeCalculator(null);
		});
	}

	private static BorrowingTransaction transactionDueOn(LocalDate dueDate) {
		LocalDate borrowDate = dueDate.minusDays(14);
		Member member = new Member(1, "Test Member");
		LibraryItem item = new LibraryItem("B1", "Test Book", ItemType.BOOK);
		return new BorrowingTransaction("T1", member, item, borrowDate, dueDate);
	}

	private static LateFeeCalculator calculatorAt(LocalDate date) {
		Instant instant = date.atStartOfDay(ZoneOffset.UTC).toInstant();
		return new LateFeeCalculator(Clock.fixed(instant, ZoneOffset.UTC));
	}
}
