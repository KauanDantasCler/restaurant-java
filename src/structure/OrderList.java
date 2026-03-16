package structure;

import model.Order;


import java.util.ArrayList;
import java.util.List;

public class OrderList {
    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }
    public void removeOrder(int id) {
        orders.removeIf(order -> order.getId() == id);
    }
    public Order findByClient(String name) {
        for (Order order : orders) {
            if (order.getClientName().equalsIgnoreCase(name)) {
                return order;
            }
        }
        return null;

    }
    public List<Order> getAllOrders() {
        return orders;
    };

    public int countOrders() {
        return orders.size();
    }
}

/*

public class OrderList {
    private Order[] orders = new Order[100];
    private  int size = 0;

    public void addOrder(Order order) {
        if (size < orders.length) {
            orders[size] = order;
            size++;
        }
    }
    public void removeOrder(int id) {
        for (int i = 0; i <size ; i++) {
            if (orders[i].getId() == id) {
                for (int j = 0; j <size ; j++) {
                    orders[j] = orders[j+1];
                }
                size--;
                break;
            }
        }
    }
    public Order[] getAllOrders() {
        return orders;
    }

    public int countOrders() {
        return size;
    }
}

 */
