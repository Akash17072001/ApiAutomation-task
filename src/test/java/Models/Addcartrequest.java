package Models;

import java.util.List;

public class Addcartrequest{
    public int userId;
    public List<Product> products;

    public Addcartrequest(int userId, List<Product> products) {
        this.userId = userId;
        this.products = products;
    }

    public static class Product {
        public int id;
        public int quantity;

        public Product(int id, int quantity) {
            this.id = id;
            this.quantity = quantity;
        }
    }
}