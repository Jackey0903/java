package com.campus.foodexchange;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.campus.foodexchange.mapper")
public class FoodExchangeApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodExchangeApplication.class, args);
	}

}
