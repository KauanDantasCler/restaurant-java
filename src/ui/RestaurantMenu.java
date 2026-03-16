package ui;

import menu.ProductList;
import model.Order;
import model.Product;
import structure.OrderFila;
import structure.OrderList;
import structure.OrderStack;

import javax.swing.*;
import java.awt.*;

public class RestaurantMenu {
    ProductList productList = new ProductList();
    OrderList orderList = new OrderList();
    OrderFila orderFila = new OrderFila();
    OrderStack orderStack = new OrderStack();

    public RestaurantMenu() {
        JFrame frame = new JFrame("Sistema do Restaurante");

        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8,1));

        JLabel title = new JLabel("Bem-vindo ao Restaurante", SwingConstants.CENTER);

        JButton addProduct = new JButton("Cadastrar Produto");
        addProduct.addActionListener(e -> {

            String name = JOptionPane.showInputDialog("Nome do produto: ");
            String priceText = JOptionPane.showInputDialog("Preço do produto: ");

            double price = Double.parseDouble(priceText);
            int id = productList.getAllProducts().size() + 1;

            Product product = new Product(id, name, price);
            productList.addProduct(product);

            JOptionPane.showMessageDialog(null, "Produto Cadastrado com Sucesso!");
        });

        JButton viewMenu = new JButton("Ver Cardápio");
        viewMenu.addActionListener(e -> {
            String menu = "";

            for (Product p : productList.getAllProducts()) {
                menu += "ID: " + p.getId()
                        + " | " + p.getName()
                        + " | R$" + p.getPrice()
                        + "\n";
            }
            JOptionPane.showMessageDialog(null, menu);
        });

        JButton makeOrder = new JButton("Fazer Pedido");
        makeOrder.addActionListener(e -> {

            String client = JOptionPane.showInputDialog("Nome do cliente: ");
            String idText = JOptionPane.showInputDialog("Dígite o id do produto: ");

            int productId = Integer.parseInt(idText);
            Product product = productList.findById(productId);

            if (product == null) {
                JOptionPane.showMessageDialog(null, "Produto não encontrado!");
                return;
            }

            Order order = new Order(client, product.getName(), product.getPrice());
            orderList.addOrder(order);
            orderFila.enfila(order);

            JOptionPane.showMessageDialog(null, "Pedido criado com sucesso!\nProduto: "
            + product.getName() + "\nPreço: R$" + product.getPrice());
        });

        JButton finishOrder = new JButton("Finalizar pedido");
        finishOrder.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Aqui você removerá o primeiro pedido da fila!");

            Order order = orderFila.defila();

            if (order == null) {
                JOptionPane.showMessageDialog(null, "Nenhum pedido na fila");
                return;
            }

            orderList.removeOrder(order.getId());
            orderStack.push(order);

            JOptionPane.showMessageDialog(null, "Pedido Finalizado!\nCliente: " + order.getClientName());
        });

        JButton viewOrders = new JButton("Ver Pedidos");
        viewOrders.addActionListener(e -> {
            String orders = "";

            for (Order o : orderList.getAllOrders()) {
                orders += "ID: " + o.getId()
                        + " | Cliente: " + o.getClientName()
                        + " | Produto: " + o.getProduct()
                        + "\n";
            }

            JOptionPane.showMessageDialog(null, orders);
        });

        JButton historyOrders = new JButton("Historico de Pedidos");
        historyOrders.addActionListener(e -> {
            String history = "";

            for (Order o : orderStack.getAll()) {
                history += "ID: " + o.getId()
                        + " | Cliente: " + o.getClientName()
                        + " | Produto: " + o.getProduct()
                        + "\n";
            }
            JOptionPane.showMessageDialog(null, history);
        });

        JButton exit = new JButton("Sair");
        exit.addActionListener(e -> {
            System.exit(0);
        });

        frame.add(title);
        frame.add(addProduct);
        frame.add(viewMenu);
        frame.add(makeOrder);
        frame.add(finishOrder);
        frame.add(viewOrders);
        frame.add(historyOrders);
        frame.add(exit);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}
