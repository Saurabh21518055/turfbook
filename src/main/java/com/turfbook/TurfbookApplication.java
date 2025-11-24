package com.turfbook;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class TurfbookApplication {

//	  @Value("${jwt.secret}")
//	    private static String secretKey;
	public static void main(String[] args) {
		SpringApplication.run(TurfbookApplication.class, args);
	}

}
