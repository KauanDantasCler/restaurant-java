package model;

public class Order {

    private static int nextId = 1;

    private int id;
    private String clientName;
    private String product;
    private double price;

    public Order (String clientName, String product, double price){
        this.id = nextId++;
        this.clientName = clientName;
        this.product = product;
        this.price = price;
    }
    public int getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }
}
