package com.lacaba.klacaba_mt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@EnableAutoConfiguration(exclude = DataSourceAutoConfiguration.class)
@SpringBootApplication
public class KlacabaMtApplication {

	public static void main(String[] args) {
		SpringApplication.run(KlacabaMtApplication.class, args);
	}

}
