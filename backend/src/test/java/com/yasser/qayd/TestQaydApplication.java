package com.yasser.qayd;

import org.springframework.boot.SpringApplication;

public class TestQaydApplication {

	public static void main(String[] args) {
		SpringApplication.from(QaydApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
