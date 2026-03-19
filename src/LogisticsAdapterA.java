public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA service;

    public LogisticsAdapterA(ExternalLogisticsServiceA service) {
        this.service = service;
    }

    public void deliverOrder(String orderId) {
        try {
            System.out.println("Лог: адаптер A обработка заказа " + orderId);
            service.shipItem(Integer.parseInt(orderId));
        } catch (Exception e) {
            System.out.println("Ошибка в адаптере A");
        }
    }

    public String getDeliveryStatus(String orderId) {
        try {
            return service.trackShipment(Integer.parseInt(orderId));
        } catch (Exception e) {
            return "Ошибка статуса A";
        }
    }

    public double calculateCost(String orderId) {
        try {
            return service.getPrice(Integer.parseInt(orderId));
        } catch (Exception e) {
            return 0;
        }
    }
}
