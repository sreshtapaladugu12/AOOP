
import java.util.ArrayList;
import java.util.List;

// Product interface
interface Product {
    String getName();
}

class ElectronicsProduct implements Product {
    private String name;

    ElectronicsProduct(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class BookProduct implements Product {
    private String name;

    BookProduct(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// FACTORY METHOD PATTERN
abstract class ProductCreator {
    public abstract Product createProduct(String name);
}

class ElectronicsCreator extends ProductCreator {
    public Product createProduct(String name) {
        return new ElectronicsProduct(name);
    }
}

class BookCreator extends ProductCreator {
    public Product createProduct(String name) {
        return new BookProduct(name);
    }
}

// Delivery interface
interface DeliveryService {
    void deliver(String productName);
}

class StandardDelivery implements DeliveryService {
    public void deliver(String productName) {
        System.out.println("Standard delivery: " + productName);
    }
}

class ExpressDelivery implements DeliveryService {
    public void deliver(String productName) {
        System.out.println("Express delivery: " + productName);
    }
}

class StorePickup implements DeliveryService {
    public void deliver(String productName) {
        System.out.println("Store pickup: " + productName);
    }
}

class SameDayDelivery implements DeliveryService {
    public void deliver(String productName) {
        System.out.println("Same-day delivery: " + productName);
    }
}

// ABSTRACT FACTORY PATTERN
interface StoreFactory {
    Product createProduct(String name);
    DeliveryService createDelivery();
}

class ElectronicsStoreFactory implements StoreFactory {
    public Product createProduct(String name) {
        return new ElectronicsProduct(name);
    }

    public DeliveryService createDelivery() {
        return new ExpressDelivery();
    }
}

class BookStoreFactory implements StoreFactory {
    public Product createProduct(String name) {
        return new BookProduct(name);
    }

    public DeliveryService createDelivery() {
        return new StandardDelivery();
    }
}

// Separate payment interface
interface PaymentMethod {
    boolean pay(double amount);
}

class CardPayment implements PaymentMethod {
    public boolean pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        System.out.println("Payment made using Card.");
        return true;
    }
}

class UpiPayment implements PaymentMethod {
    public boolean pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        System.out.println("Payment made using UPI.");
        return true;
    }
}

class NetBankingPayment implements PaymentMethod {
    public boolean pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        System.out.println("Payment made using Net Banking.");
        return true;
    }
}

// Separate discount interface
interface DiscountPolicy {
    double applyDiscount(double amount);
}

class NoDiscount implements DiscountPolicy {
    public double applyDiscount(double amount) {
        return amount;
    }
}

class PercentageDiscount implements DiscountPolicy {
    private double percentage;

    PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Invalid discount percentage");
        }
        this.percentage = percentage;
    }

    public double applyDiscount(double amount) {
        return amount - (amount * percentage / 100);
    }
}

// BUILDER PATTERN
class Order {
    private String orderId;
    private Product product;
    private PaymentMethod payment;
    private DiscountPolicy discount;
    private DeliveryService delivery;

    private Order(Builder builder) {
        orderId = builder.orderId;
        product = builder.product;
        payment = builder.payment;
        discount = builder.discount;
        delivery = builder.delivery;
    }

    public void processOrder(double amount) {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Product: " + product.getName());

        double finalAmount = discount.applyDiscount(amount);

        System.out.println("Final amount: Rs." + finalAmount);

        if (payment.pay(finalAmount)) {
            delivery.deliver(product.getName());
            System.out.println("Order completed successfully.");
        }
    }

    static class Builder {
        private String orderId;
        private Product product;
        private PaymentMethod payment;
        private DiscountPolicy discount;
        private DeliveryService delivery;

        Builder(String orderId) {
            this.orderId = orderId;
        }

        Builder product(Product product) {
            this.product = product;
            return this;
        }

        Builder payment(PaymentMethod payment) {
            this.payment = payment;
            return this;
        }

        Builder discount(DiscountPolicy discount) {
            this.discount = discount;
            return this;
        }

        Builder delivery(DeliveryService delivery) {
            this.delivery = delivery;
            return this;
        }

        Order build() {
            if (product == null || payment == null
                    || discount == null || delivery == null) {
                throw new IllegalStateException(
                        "All order details are required");
            }

            return new Order(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("E-COMMERCE PLATFORM");
        System.out.println("-------------------");

        // Factory Method
        ProductCreator creator = new ElectronicsCreator();
        Product product = creator.createProduct("Laptop");

        // Abstract Factory
        StoreFactory store = new ElectronicsStoreFactory();

        Product storeProduct = store.createProduct("Smartphone");
        DeliveryService delivery = store.createDelivery();

        // Builder Pattern
        Order order = new Order.Builder("ORD101")
                .product(product)
                .payment(new UpiPayment())
                .discount(new PercentageDiscount(10))
                .delivery(new ExpressDelivery())
                .build();

        order.processOrder(50000);

        System.out.println("\nCREATIONAL PATTERN DEMONSTRATION");
        System.out.println("Factory Method: " + product.getName());
        System.out.println("Abstract Factory: "
                + storeProduct.getName());
        delivery.deliver(storeProduct.getName());

        // Composition: 3 payment methods x 4 delivery methods
        PaymentMethod[] payments = {
            new CardPayment(),
            new UpiPayment(),
            new NetBankingPayment()
        };

        DeliveryService[] deliveries = {
            new StandardDelivery(),
            new ExpressDelivery(),
            new StorePickup(),
            new SameDayDelivery()
        };

        System.out.println("\nPAYMENT AND DELIVERY COMBINATIONS");
        System.out.println("Total combinations: "
                + payments.length * deliveries.length);

        // Dependency Injection
        OrderService service =
                new OrderService(new UpiPayment(),
                        new ExpressDelivery());

        service.checkout("Headphones", 2000);
    }
}

// Composition-based order service
class OrderService {
    private PaymentMethod payment;
    private DeliveryService delivery;

    OrderService(PaymentMethod payment,
                 DeliveryService delivery) {
        this.payment = payment;
        this.delivery = delivery;
    }

    public void checkout(String product, double amount) {
        System.out.println("\nDEPENDENCY INJECTION");
        System.out.println("Product: " + product);

        if (payment.pay(amount)) {
            delivery.deliver(product);
            System.out.println("Checkout successful.");
        }
    }
}
