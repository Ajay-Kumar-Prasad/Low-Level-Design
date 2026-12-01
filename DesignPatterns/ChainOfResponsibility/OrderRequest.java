public class OrderRequest {

    private boolean authenticated;
    private boolean validAddress;
    private boolean paymentSuccessful;
    private boolean restaurantAvailable;

    public OrderRequest(
            boolean authenticated,
            boolean validAddress,
            boolean paymentSuccessful,
            boolean restaurantAvailable) {

        this.authenticated = authenticated;
        this.validAddress = validAddress;
        this.paymentSuccessful = paymentSuccessful;
        this.restaurantAvailable = restaurantAvailable;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public boolean hasValidAddress() {
        return validAddress;
    }

    public boolean isPaymentSuccessful() {
        return paymentSuccessful;
    }

    public boolean isRestaurantAvailable() {
        return restaurantAvailable;
    }
}