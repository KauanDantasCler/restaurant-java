package structure;

import model.Order;


import java.util.LinkedList;
import java.util.Queue;

public class OrderFila {
    private Queue<Order> queue = new LinkedList<>();
    public void enfila(Order order) {
        queue.add(order);
    }
    public Order defila() {
        return queue.poll();
    }
}


/*
public class OrderFila {
    private Order[] fila = new Order[100];

    private int front = 0;
    private int rear = 0;

    public void enfila(Order order) {
        if (rear < fila.length) {
            fila[rear] = order;
            rear++;
        }
    }

    public Order defila() {
        if (front == rear) {
            return null;
        }

        Order order = fila[front];
        front++;

        return order;
    }
}

 */