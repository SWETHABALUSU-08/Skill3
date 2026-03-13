package com.product;

import com.product.dao.ProductDAO;
import com.product.entity.Product;
import com.product.util.HibernateUtil;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();

        System.out.println("=== INSERTING 8 PRODUCTS ===");
        dao.saveProduct(new Product("Laptop", "Electronics", 45000.0, 10));
        dao.saveProduct(new Product("Mouse", "Electronics", 500.0, 50));
        dao.saveProduct(new Product("Keyboard", "Electronics", 1500.0, 30));
        dao.saveProduct(new Product("Monitor", "Electronics", 12000.0, 15));
        dao.saveProduct(new Product("Chair", "Furniture", 3500.0, 20));
        dao.saveProduct(new Product("Table", "Furniture", 8000.0, 0));
        dao.saveProduct(new Product("Lamp", "Furniture", 1200.0, 25));
        dao.saveProduct(new Product("Headphones", "Electronics", 2500.0, 40));
        System.out.println("Products inserted successfully!\n");

        System.out.println("=== 3. PRODUCTS SORTED BY PRICE (ASCENDING) ===");
        List<Product> ascProducts = dao.getProductsSortedByPriceAsc();
        ascProducts.forEach(System.out::println);

        System.out.println("\n=== 3. PRODUCTS SORTED BY PRICE (DESCENDING) ===");
        List<Product> descProducts = dao.getProductsSortedByPriceDesc();
        descProducts.forEach(System.out::println);

        System.out.println("\n=== 4. PRODUCTS SORTED BY QUANTITY (HIGHEST FIRST) ===");
        List<Product> quantityProducts = dao.getProductsSortedByQuantityDesc();
        quantityProducts.forEach(System.out::println);

        System.out.println("\n=== 5a. FIRST 3 PRODUCTS (PAGINATION) ===");
        List<Product> firstThree = dao.getFirstThreeProducts();
        firstThree.forEach(System.out::println);

        System.out.println("\n=== 5b. NEXT 3 PRODUCTS (PAGINATION) ===");
        List<Product> nextThree = dao.getNextThreeProducts();
        nextThree.forEach(System.out::println);
        System.out.println("\n=== 6a. TOTAL PRODUCT COUNT ===");
        Long totalCount = dao.getTotalProductCount();
        
        System.out.println("Total Products: " + totalCount);
        System.out.println("\n=== 6b. PRODUCTS WITH QUANTITY > 0 ===");
        Long countWithStock = dao.getProductCountWithQuantityGreaterThanZero();
        System.out.println("Products with quantity > 0: " + countWithStock);
        System.out.println("\n=== 6c. PRODUCT COUNT GROUPED BY DESCRIPTION ===");
        List<Object[]> countByDesc = dao.getProductCountGroupedByDescription();
        for (Object[] row : countByDesc) {
            System.out.println("Description: " + row[0] + ", Count: " + row[1]);
        }
        System.out.println("\n=== 6d. MINIMUM AND MAXIMUM PRICE ===");
        Double minPrice = dao.getMinPrice();
        Double maxPrice = dao.getMaxPrice();
        System.out.println("Minimum Price: " + minPrice);
        System.out.println("Maximum Price: " + maxPrice);
        System.out.println("\n=== 7. PRODUCTS GROUPED BY DESCRIPTION ===");
        List<Object[]> groupedProducts = dao.getProductsGroupedByDescription();
        for (Object[] row : groupedProducts) {
            System.out.println("Description: " + row[0] + ", Count: " + row[1] + ", Avg Price: " + row[2]);
        }
        System.out.println("\n=== 8. PRODUCTS IN PRICE RANGE (1000 - 10000) ===");
        List<Product> priceRange = dao.getProductsInPriceRange(1000.0, 10000.0);
        priceRange.forEach(System.out::println);
        System.out.println("\n=== 9a. PRODUCTS STARTING WITH 'L' ===");
        List<Product> startingWithL = dao.getProductsStartingWith("L");
        startingWithL.forEach(System.out::println);
        System.out.println("\n=== 9b. PRODUCTS ENDING WITH 'e' ===");
        List<Product> endingWithE = dao.getProductsEndingWith("e");
        endingWithE.forEach(System.out::println);

        System.out.println("\n=== 9c. PRODUCTS CONTAINING 'o' ===");
        List<Product> containingO = dao.getProductsContaining("o");
        containingO.forEach(System.out::println);

        System.out.println("\n=== 9d. PRODUCTS WITH EXACT LENGTH 5 ===");
        List<Product> exactLength = dao.getProductsWithExactLength(5);
        exactLength.forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}
