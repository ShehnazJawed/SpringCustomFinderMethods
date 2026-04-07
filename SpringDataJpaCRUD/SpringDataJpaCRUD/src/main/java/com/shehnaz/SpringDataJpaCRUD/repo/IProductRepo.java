package com.shehnaz.SpringDataJpaCRUD.repo;

import com.shehnaz.SpringDataJpaCRUD.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface IProductRepo extends JpaRepository<Product,Integer> {
    List<Product> findByPrice(Double price);
    //List<Product> findByPriceIs(Double price);
    //List<Product> findByPriceEquals(Double price);
//    List<Product> findByPriceGreaterThan(Double price);
//    List<Product> findByPriceLessThan(Double price);
//    List<Product> findByPriceBetween(Double minPrice,Double maxPrice);
//    List<Product> findByCategory(String category);
    List<Product> findByCategoryInAndPriceBetween(List<String> categories,Double minPrice,Double maxPrice);






}
