package com.shehnaz.SpringDataJpaCRUD;

import com.shehnaz.SpringDataJpaCRUD.entity.Product;
import com.shehnaz.SpringDataJpaCRUD.service.IProductService;
import jdk.swing.interop.SwingInterOpUtils;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class SpringDataJpaCrudApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpaCrudApplication.class, args);
		IProductService service = container.getBean(IProductService.class);
//        service.findByPrice(300.0).forEach(p-> System.out.println(p));
//		service.searchByPriceGreaterThan(300.0).forEach(p-> System.out.println(p));
//		service.searchByPriceLessThan(300.0).forEach(p-> System.out.println(p));
//		service.searchByPriceBetween(300.0,5000.0).forEach(p-> System.out.println(p));
//		service.searchByCategory("Mobile").forEach(p-> System.out.println(p));
		List<String> categories=Arrays.asList("Mobile");
		service.searchByCategoryInAndPriceBetween(categories,500.0,10000.0).forEach(p-> System.out.println(p));

	}

}
