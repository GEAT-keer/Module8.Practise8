public class Main {
    public static void main(String[] args) {
    // -- Decorator --
        IReport report1 = new SalesReport();
        report1 = new DateFilterDecorator(report1, "01.01", "03.01");
        report1 = new SortingDecorator(report1, "по сумме");
        report1 = new CsvExportDecorator(report1);
        System.out.println(report1.generate());

        System.out.println();

        IReport report2 = new UserReport();
        report2 = new SortingDecorator(report2, "по имени");
        report2 = new PdfExportDecorator(report2);
        System.out.println(report2.generate());

    // -- Adapter --
        IInternalDeliveryService service1 = DeliveryServiceFactory.getService("internal");
        service1.deliverOrder("101");
        System.out.println(service1.getDeliveryStatus("101"));
        System.out.println("Стоимость: " + service1.calculateCost("101"));

        System.out.println();

        IInternalDeliveryService service2 = DeliveryServiceFactory.getService("A");
        service2.deliverOrder("102");
        System.out.println(service2.getDeliveryStatus("102"));
        System.out.println("Стоимость: " + service2.calculateCost("102"));

        System.out.println();

        IInternalDeliveryService service3 = DeliveryServiceFactory.getService("B");
        service3.deliverOrder("103");
        System.out.println(service3.getDeliveryStatus("103"));
        System.out.println("Стоимость: " + service3.calculateCost("103"));

        System.out.println();

        IInternalDeliveryService service4 = DeliveryServiceFactory.getService("C");
        service4.deliverOrder("104");
        System.out.println(service4.getDeliveryStatus("104"));
        System.out.println("Стоимость: " + service4.calculateCost("104"));
    }
}
