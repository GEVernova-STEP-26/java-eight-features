package Product_Sales_Analysis;
import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Sale> sales = Arrays.asList(
                new Sale(1, 15, 100),
                new Sale(3, 20, 150),
                new Sale(1, 10, 100),
                new Sale(2, 25, 200),
                new Sale(4, 10, 200)
        );

        List<ProductSales> topProducts =
                sales.stream()
                        .filter(s -> s.getQuantity() > 10)
                        .collect(Collectors.groupingBy(
                                Sale::getProductId,
                                Collectors.summingDouble(s -> s.getQuantity() * s.getPrice())
                        ))
                        .entrySet()
                        .stream()
                        .map(e -> new ProductSales(e.getKey(), e.getValue()))
                        .sorted(Comparator.comparingDouble(ProductSales::getTotalRevenue).reversed())
                        .limit(5)
                        .collect(Collectors.toList());

        topProducts.forEach(System.out::println);
    }
}