public class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        if (type.equalsIgnoreCase("internal")) {
            return new InternalDeliveryService();
        } else if (type.equalsIgnoreCase("A")) {
            return new LogisticsAdapterA(new ExternalLogisticsServiceA());
        } else if (type.equalsIgnoreCase("B")) {
            return new LogisticsAdapterB(new ExternalLogisticsServiceB());
        } else if (type.equalsIgnoreCase("C")) {
            return new LogisticsAdapterC(new ExternalLogisticsServiceC());
        }
        return null;
    }
}
