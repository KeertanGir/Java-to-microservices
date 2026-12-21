package ProductCatalog;

public class Product {

    private int productId;
    private String productName;
    private double productPrice;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        if(!(productId <= 0)){
            this.productId = productId;
        }

    }
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if(!productName.isBlank() && !productName.equals(" "))
            this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {

        if(! (productPrice <= 0))
            this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                '}';
    }
}
