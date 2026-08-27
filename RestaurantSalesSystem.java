class Customer {
    int customerId;
    String name;

    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }
}

class MenuItem {
    int itemId;
    String itemName;
    double price;

    MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    void displayItem() {
        System.out.println(itemName + " - Rs." + price);
    }
}

class Order {
    int orderId;
    Customer customer;
    MenuItem item;

    Order(int orderId, Customer customer, MenuItem item) {
        this.orderId = orderId;
        this.customer = customer;
        this.item = item;
    }

    void displayOrder() {
        System.out.println("Order ID : " + orderId);
        System.out.println("Customer : " + customer.name);
        System.out.println("Item     : " + item.itemName);
        System.out.println("Price    : Rs." + item.price);
    }
}

public class RestaurantSalesSystem {
    public static void main(String[] args) {

        Customer c1 = new Customer(101, "Rajan");

        MenuItem m1 = new MenuItem(1, "Pizza", 300);

        Order o1 = new Order(5001, c1, m1);

        o1.displayOrder();
    }
}