package hungpt.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Product {
    private String id;
    private String name;
    private double price;
    private int stock;
    private String decription;
    private Date date;


    public Product(String id, String name, double price, int stock, String decription, Date date) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.decription = decription;
        this.date = date;
    }

    public Product() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }


    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return String.format("| %-4s | %-25s | %-10.2f | %-5d | %-10s | %-20s |\n",
                id,
                name,
                price,
                stock,
                decription,
                sdf.format(date)
        );
    }
}
