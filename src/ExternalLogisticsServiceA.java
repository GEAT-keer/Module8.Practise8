public class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("ServiceA отправка товара: " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "ServiceA статус: в пути";
    }

    public double getPrice(int itemId) {
        return 700;
    }
}
