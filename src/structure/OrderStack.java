package structure;

import model.Order;


import java.util.List;
import java.util.Stack;

public class OrderStack {

    private Stack<Order> stack = new Stack<>();

    public void push(Order order) {
        stack.push(order);
    }

    public Order pop() {
        return  stack.pop();
    }

    public List<Order> getAll() {
        return stack;
    }
}


/*
public class OrderStack {
    private Order[] stack = new Order[100];

    private  int top = -1;

    public void push(Order order) {
        if (top < stack.length) {
            top++;
            stack[top] = order;
        }
    }

    public Order pop() {
        if (top == -1) {
            return null;
        }

        Order order = stack[top];
        top--;

        return order;
    }
    public Order[] getAll() {
        return stack;
    }
}

 */