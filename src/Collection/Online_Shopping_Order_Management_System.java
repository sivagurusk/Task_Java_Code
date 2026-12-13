package Collection;

import java.util.*;

class Order {
    int orderId;
    int customerId;
    int productId;
    String productName;
    int priority;

    Order(int orderId, int customerId, int productId,
          String productName, int priority) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.productName = productName;
        this.priority = priority;
    }
    public String toString() {

        return "Order ID: " + orderId +
               ", Customer ID: " + customerId +
               ", Product ID: " + productId +
               ", Product: " + productName +
               ", Priority: " + priority;
    }
}
public class Online_Shopping_Order_Management_System {
    public static void main(String[] args) {

        ArrayList<Order> orders = new ArrayList<>();

        Deque<Order> pendingOrders = new ArrayDeque<>();

        HashMap<Integer, Order> orderMap = new HashMap<>();

        PriorityQueue<Order> priorityOrders =
                new PriorityQueue<>(
                    Comparator.comparingInt(o -> o.priority)
                );

        HashSet<Integer> customerIds = new HashSet<>();

        Stack<Order> cancelledOrders = new Stack<>();

        TreeSet<Integer> productIds = new TreeSet<>();

        TreeMap<Integer, Order> sortedOrders = new TreeMap<>();

        // Create Orders

        Order o1 = new Order(103, 501, 3003, "Laptop", 2);

        Order o2 = new Order(101, 502, 3001, "Mobile", 1);

        Order o3 = new Order(102, 503, 3002, "Headphone", 3);

        Order[] orderList = {o1, o2, o3};

        // Store Orders

        for (Order o : orderList) {

            orders.add(o);

            pendingOrders.addLast(o);

            orderMap.put(o.orderId, o);

            customerIds.add(o.customerId);

            productIds.add(o.productId);

            sortedOrders.put(o.orderId, o);
        }

        // Priority Queue
        priorityOrders.add(o1);
        priorityOrders.add(o2);
        priorityOrders.add(o3);

        // ArrayList
        System.out.println("\n--- ALL CUSTOMER ORDERS ---");

        for (Order o : orders) {
            System.out.println(o);
        }

        // Deque
        System.out.println("\n--- PENDING ORDERS ---");
        System.out.println(pendingOrders);

        // HashMap
        System.out.println("\n--- SEARCH ORDER ---");
        System.out.println(orderMap.get(101));

        // PriorityQueue
        System.out.println("\n--- PRIORITY ORDER PROCESSING ---");

        while (!priorityOrders.isEmpty()) {

            System.out.println(priorityOrders.poll());
        }

        // HashSet
        System.out.println("\n--- UNIQUE CUSTOMER IDS ---");
        System.out.println(customerIds);

        // Stack
        cancelledOrders.push(o2);
        cancelledOrders.push(o3);

        System.out.println("\n--- RECENTLY CANCELLED ORDER ---");
        System.out.println(cancelledOrders.peek());

        // TreeSet
        System.out.println("\n--- SORTED PRODUCT IDS ---");
        System.out.println(productIds);

        // TreeMap
        System.out.println("\n--- SORTED ORDER DETAILS ---");

        for (Map.Entry<Integer, Order> entry :
                sortedOrders.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Deque Operations
        System.out.println("\n--- PENDING ORDER OPERATIONS ---");

        pendingOrders.addFirst(o3);

        System.out.println("First Pending Order: " +
                pendingOrders.peekFirst());

        pendingOrders.removeLast();

        System.out.println("Updated Pending Orders: " + pendingOrders);
    }
}