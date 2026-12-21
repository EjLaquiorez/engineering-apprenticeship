package library.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import library.model.ItemStatus;
import library.model.ItemType;
import library.model.LibraryItem;
import library.model.Member;
import library.model.BorrowingTransaction;

class BorrowingServiceTest {

    @Test
    void borrowItem_shouldCreateTransactionAndMarkItemAsBorrowed() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();
        BorrowingTransaction transaction = borrowingService.borrowItem(member, item);
        assertNotNull(transaction);
        assertSame(member, transaction.getMember());
        assertSame(item, transaction.getLibraryItem());
        assertEquals(ItemStatus.BORROWED, item.getStatus());
        assertTrue(transaction.isActive());
        
    }

    @Test
    void borrowItem_shouldRejectInactiveMember() {
        Member member = new Member(1, "John");  
        member.deactivate();

        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();

        assertThrows(IllegalStateException.class, () -> {
            borrowingService.borrowItem(member, item);
        });
        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
    }

    @Test
    void borrowItem_shouldRejectAlreadyBorrowedItem() {
        Member firstMember = new Member(1, "John");
        Member secondMember = new Member(2, "Jane");

        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();

        borrowingService.borrowItem(firstMember, item);

        assertThrows(IllegalStateException.class, () -> {
            borrowingService.borrowItem(secondMember, item);
        });

        assertEquals(ItemStatus.BORROWED, item.getStatus());
    }

    @Test
    void borrowItem_shouldRejectRetiredItem() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        item.retire();
        BorrowingService borrowingService = new BorrowingService();

        assertThrows(IllegalStateException.class, () -> {
            borrowingService.borrowItem(member, item);
        });

        assertEquals(ItemStatus.RETIRED, item.getStatus());
    }

    @Test
    void returnItem_shouldCompleteTransactionAndMarkItemAsAvailable() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();

        BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

        borrowingService.returnItem(transaction);

        assertFalse(transaction.isActive());
        assertNotNull(transaction.getReturnDate());
        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
    }

    @Test
    void returnItem_shouldAllowInactiveMemberToReturnItem() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();

        BorrowingTransaction transaction = borrowingService.borrowItem(member, item);
        member.deactivate();

        borrowingService.returnItem(transaction);

        assertFalse(transaction.isActive());
        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
        assertNotNull(transaction.getReturnDate());
    }

    @Test
    void returnItem_shouldRejectAlreadyCompletedTransaction() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();
        BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

        borrowingService.returnItem(transaction);

        assertThrows(IllegalStateException.class, () -> {
            borrowingService.returnItem(transaction);
        });
    }

    @Test
    void returnItem_shouldRejectItemAlreadyReturnedDirectly() {
        Member member = new Member(1, "John");
        LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
        BorrowingService borrowingService = new BorrowingService();
        BorrowingTransaction transaction = borrowingService.borrowItem(member, item);
        item.returnItem();

        assertThrows(IllegalStateException.class, () -> {
            borrowingService.returnItem(transaction);
        });

        assertTrue(transaction.isActive());
        assertNull(transaction.getReturnDate());
        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
    }

}