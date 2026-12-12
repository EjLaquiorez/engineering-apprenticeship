package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemberTest {
	@Test
	void newMember_shouldBeActive() {
		Member member = new Member(1, "John");

		assertEquals(MemberStatus.ACTIVE, member.getStatus());
	}

	@Test
	void newMember_shouldKeepAssignedMemberId() {
		Member member = new Member(1, "John");

		assertEquals(1, member.getMemberId());
	}

	@Test
	void newMember_shouldKeepAssignedNameValue() {
		Member member = new Member(1, "John");

		assertEquals("John", member.getName());
	}

	@Test
	void deactivate_shouldSetStatusToInactive() {
		Member member = new Member(1, "John");

		member.deactivate();

		assertEquals(MemberStatus.INACTIVE, member.getStatus());
	}

	@Test
	void activate_shouldMarkMemberAsActive() {
		Member member = new Member(1, "John");

		member.deactivate();
		member.activate();

		assertEquals(MemberStatus.ACTIVE, member.getStatus());
	}

	@Test
	void setName_shouldUpdateMemberName() {
		Member member = new Member(1, "John");

		member.setName("Michael");

		assertEquals("Michael", member.getName());
	}
}
