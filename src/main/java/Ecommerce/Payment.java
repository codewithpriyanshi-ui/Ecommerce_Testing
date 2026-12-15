package Ecommerce;

public class Payment {

    private String paymentMethod;
    private double amount;
    private boolean paymentCompleted;

    public Payment() {
        this.paymentCompleted=false;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod=paymentMethod; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount=amount; }

    public boolean isPaymentCompleted() { return paymentCompleted; }

    public boolean processPayment(boolean isLoggedIn, String method, double totalAmount, double paidAmount) {
        if (!isLoggedIn || method == null || method.isEmpty() || totalAmount <= 0) {
            return false;
        }
        if (paidAmount >= totalAmount) {
            this.paymentMethod=method;
            this.amount=paidAmount;
            this.paymentCompleted=true;
            return true;
        }
        return false;
    }
}
