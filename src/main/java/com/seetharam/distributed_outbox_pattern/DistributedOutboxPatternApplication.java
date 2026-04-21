package com.seetharam.distributed_outbox_pattern;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DistributedOutboxPatternApplication {

	public static void main(String[] args) {
		SpringApplication.run(DistributedOutboxPatternApplication.class, args);
	}

}
