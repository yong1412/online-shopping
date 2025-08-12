public class CartItem {
    private String productId;
    private String productName;
    private String userId;
    private int quantity;

    public CartItem(String productId, String productName, String userId, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.userId = userId;
        this.quantity = quantity;
    }

    public CartItem(String productId, String userId, int quantity) {
        this.productId = productId;
        this.userId = userId;
        this.quantity = quantity;
    }

    public CartItem(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public CartItem() {
        this.productId = "";
        this.productName = "";
        this.userId = "";
        this.quantity = 0;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format(productId, productName, quantity);
    }
}
