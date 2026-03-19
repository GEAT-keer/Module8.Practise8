public class LogisticsAdapterC implements IInternalDeliveryService {
    private ExternalLogisticsServiceC service;

    public LogisticsAdapterC(ExternalLogisticsServiceC service) {
        this.service = service;
    }

    public void deliverOrder(String orderId) {
        try {
            System.out.println("Лог: адаптер C обработка заказа " + orderId);
            service.dispatch(orderId);
        } catch (Exception e) {
            System.out.println("Ошибка в адаптере C");
        }
    }

    public String getDeliveryStatus(String orderId) {
        try {
            return service.status(orderId);
        } catch (Exception e) {
            return "Ошибка статуса C";
        }
    }

    public double calculateCost(String orderId) {
        try {
            return service.price(orderId);
        } catch (Exception e) {
            return 0;
        }
    }
}
