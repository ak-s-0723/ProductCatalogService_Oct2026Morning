package org.example.productcatalogservice_oct2026morning.services;

import org.example.productcatalogservice_oct2026morning.dtos.SortParam;
import org.example.productcatalogservice_oct2026morning.models.Product;
import org.example.productcatalogservice_oct2026morning.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JpaSearchService implements ISearchService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber, List<SortParam> sortParams) {
        Sort sortbyPriceAsc = Sort.by("price");
        Sort sortByIdDesc = Sort.by("id").descending();
        Sort sort = sortbyPriceAsc.and(sortByIdDesc);
        return productRepo.findByNameEquals(query, PageRequest.of(pageNumber,pageSize,sort));
    }
}