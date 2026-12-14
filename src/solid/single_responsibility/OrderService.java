package solid.single_responsibility;

public class OrderService {
    // 1. Holds references to the 3 single-purpose specialists
    private final PriceCalculator priceCalculator;
    private final OrderRepo orderRepository;
    private final NOtification notificationService;

    // 2. Receives them via constructor (Constructor Injection)
    public OrderService(PriceCalculator priceCalculator,
                        OrderRepo orderRepository,
                        NOtification notificationService) {
        if (priceCalculator == null || orderRepository == null || notificationService == null) {
            throw new IllegalArgumentException("Dependencies cannot be null");
        }
        this.priceCalculator = priceCalculator;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    // 3. Its ONLY job is orchestrating the workflow in order
    public void placeOrder(String orderId, String customerEmail, double basePrice, String couponCode) {
        if (orderId == null || orderId.isBlank() || customerEmail == null || customerEmail.isBlank() || basePrice <= 0) {
            throw new IllegalArgumentException("Invalid order request");
        }

        double finalPrice = priceCalculator.calculatePrice(basePrice, couponCode);
        orderRepository.saveORder(orderId, finalPrice);
        notificationService.notifyUser(customerEmail, orderId, finalPrice);
    }
}
