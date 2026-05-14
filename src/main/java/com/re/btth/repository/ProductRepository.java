package com.re.btth.repository;

import com.re.btth.dto.ProductSummaryDTO;
import com.re.btth.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findProductsByNameContaining(String keyword);

    @Query("SELECT p FROM Product p WHERE p.price >= :minPrice")
    List<Product> findProductsMinPrice(@Param("minPrice") double minPrice);

    @Query("""
            SELECT p FROM Product p
            WHERE (:keyword is NULL OR p.name LIKE %:keyword%)
            AND (:minPrice is NULL OR p.price >= :minPrice)
            AND (:maxPrice is NULL OR p.price <= :maxPrice)
            AND (:category is NULL or p.category = :category)                                  
            """)
    Page<Product> searchProduct(
            @Param("keyword") String keyword,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            @Param("category") String category,
            Pageable pageable);

    @Query("""
            SELECT new com.re.btth.dto.ProductSummaryDTO(
                        p.name, p.price, p.stock, p.category
                        )
            FROM Product p
            """)
    List<ProductSummaryDTO> findProductSummary();
}
