public class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("ServiceB отправка: " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "ServiceB статус: доставлено";
    }

    public double computeCost(String packageInfo) {
        return 800;
    }
}
