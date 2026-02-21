import java.util.*;
import java.util.stream.*;
import java.util.Map.Entry;

class Order {

    private String product;
    private double cost;

    public Order(String product, double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public double getCost() {
        return cost;
    }
}

public class StreamCollectorsExample {

    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        System.out.println(orders.getClass());

        // Step 1 & 2: Group and calculate total cost
        Map<String, Double> totalCostByProduct =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getProduct,
                                Collectors.summingDouble(Order::getCost)
                        ));

        // Step 3, 4, 5: Sort, limit, print
        List<Entry<String, Double>> top3 =
                totalCostByProduct.entrySet()
                        .stream()
                        .sorted(Entry.<String, Double>comparingByValue().reversed())
                        .limit(3)
                        .collect(Collectors.toList());

        // Output result
        System.out.println("Top 3 most expensive products:");

        top3.forEach(entry ->
                System.out.println(entry.getKey() + " : " + entry.getValue())
        );
    }
}