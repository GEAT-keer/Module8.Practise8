public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB service;

    public LogisticsAdapterB(ExternalLogisticsServiceB service) {
        this.service = service;
    }

    public void deliverOrder(String orderId) {
        try {
            System.out.println("Лог: адаптер B обработка заказа " + orderId);
            service.sendPackage(orderId);
        } catch (Exception e) {
            System.out.println("Ошибка в адаптере B");
        }
    }

    public String getDeliveryStatus(String orderId) {
        try {
            return service.checkPackageStatus(orderId);
        } catch (Exception e) {
            return "Ошибка статуса B";
        }
    }

    public double calculateCost(String orderId) {
        try {
            return service.computeCost(orderId);
        } catch (Exception e) {
            return 0;
        }
    }
}