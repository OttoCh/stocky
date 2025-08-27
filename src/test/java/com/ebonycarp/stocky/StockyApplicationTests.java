package com.ebonycarp.stocky;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;

@SpringBootTest
class StockyApplicationTests {

	@Test
	void verifyModularity() {
		ApplicationModules.of(StockyApplication.class).verify();
	}

}
