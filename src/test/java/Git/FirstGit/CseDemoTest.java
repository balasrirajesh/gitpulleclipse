package Git.FirstGit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CseDemoTest {
	CseDemo cse=new CseDemo();
	

	@Test
	void test1() {
		assertEquals(5,cse.add(2, 3));
	}
	void test2() {
		assertEquals(6,cse.mul(2, 3));
	}
}
