package com.shehnaz.SpringDataJpaCRUD.service;

import com.shehnaz.SpringDataJpaCRUD.entity.Product;
import com.shehnaz.SpringDataJpaCRUD.repo.IProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements IProductService{

    @Autowired
    private IProductRepo iProductRepo;


    @Override
    public List<Product> findByPrice(Double price) {
        return iProductRepo.findByPrice(price);
    }



//    @Override
//    public List<Product> searchByPriceGreaterThan(Double price) {
//        return iProductRepo.findByPriceGreaterThan(price);
//    }
//
//    @Override
//    public List<Product> searchByPriceLessThan(Double price) {
//        return iProductRepo.findByPriceLessThan(price);
//    }
//
//    @Override
//    public List<Product> searchByPriceBetween(Double minPrice, Double maxPrice) {
//        return iProductRepo.findByPriceBetween(minPrice, maxPrice);
//    }
//
//    @Override
//    public List<Product> searchByCategory(String category) {
//        return iProductRepo.findByCategory(category);
//    }
@Override
public List<Product> searchByCategoryInAndPriceBetween(List<String> categories, Double minPrice, Double maxPrice) {
    return iProductRepo.findByCategoryInAndPriceBetween(categories,minPrice,maxPrice);
}
}
