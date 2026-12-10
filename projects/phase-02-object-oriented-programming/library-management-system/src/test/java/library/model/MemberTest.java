package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemberTest {
	@Test
	void newMember_shouldBeActive() {
		Member member = new Member(1, "John");

		assertEquals(MemberStatus.ACTIVE, member.getStatus());
	}
}
