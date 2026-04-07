package com.shehnaz.SpringDataJpaCRUD.service;

import com.shehnaz.SpringDataJpaCRUD.entity.Product;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IProductService {
    List<Product> findByPrice(Double price);
//    List<Product> findByPriceIs(Double price);
//    List<Product> findByPriceEquals(Double price);
//      List<Product> searchByPriceGreaterThan(Double price);
//      List<Product> searchByPriceLessThan(Double price);
//    List<Product> searchByPriceBetween(Double minPrice,Double maxPrice);
//    List<Product> searchByCategory(String category);
    List<Product> searchByCategoryInAndPriceBetween(List<String> categories,Double minPrice,Double maxPrice);


}