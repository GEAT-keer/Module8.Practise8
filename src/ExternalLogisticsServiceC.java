public class ExternalLogisticsServiceC {
    public void dispatch(String code) {
        System.out.println("ServiceC отправка: " + code);
    }

    public String status(String code) {
        return "ServiceC статус: обработка";
    }

    public double price(String code) {
        return 650;
    }
}
