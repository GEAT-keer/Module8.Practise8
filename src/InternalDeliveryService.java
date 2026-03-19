public class InternalDeliveryService implements IInternalDeliveryService {
    public void deliverOrder(String orderId) {
        System.out.println("Внутренняя доставка заказа: " + orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return "Статус внутренней доставки: доставляется";
    }

    public double calculateCost(String orderId) {
        return 500;
    }
}
