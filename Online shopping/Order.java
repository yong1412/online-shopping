public class Order extends CartItem{
    String orderId;
    String orderDate;
    String status; // e.g. Pending, Shipped, Delivered
    String paymentMethod; // e.g. Credit Card, PayPal

    public Order(String productId, String productName, String userId, int quantity, String orderId, String address, String orderDate, String status, String paymentMethod) {
        super(productId, productName, userId, quantity);
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    public Order(String orderId, String productId, String userId, String orderDate, String status, String paymentMethod, int quantity) {
        super(productId, userId, quantity);
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    public Order() {
        super();
        this.orderId = "";
        this.orderDate = "";
        this.status = "Pending";
        this.paymentMethod = "";
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String toString() {
        return String.format("Order ID: %s | Product ID: %s | Product Name: %s | Quantity: %d | Order Date: %s | Status: %s | Payment Method: %s",
                orderId, getProductId(), getProductName(), getQuantity(), orderDate, status, paymentMethod);
    }
}
