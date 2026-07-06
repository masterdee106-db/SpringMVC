package springmvc.model;

public class Product {
    private int productId;
    private String brand;
    private String productName;
    private double productPrice;
    private int stock;

    public Product(){}
    public Product(int productId, String brand, String productName, double productPrice, int stock) {
        this.productId = productId;
        this.brand = brand;
        this.productName = productName;
        this.productPrice = productPrice;
        this.stock = stock;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
