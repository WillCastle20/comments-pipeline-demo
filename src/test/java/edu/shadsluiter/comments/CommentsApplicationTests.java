package edu.shadsluiter.comments;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class CommentsApplicationTests {

	@Test
	void contextLoads() {
	}

@Test
void intentionalCiFailure() {
    assertTrue(false, "Intentional CST-323 CI failure");
}

}
