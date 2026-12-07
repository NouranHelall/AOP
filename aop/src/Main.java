import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {
        NotificationSevice target = new NotificationServiceImpl();
        LoggingHandler handler = new LoggingHandler(target);
        NotificationSevice proxy = (NotificationSevice) Proxy.newProxyInstance(
                NotificationSevice.class.getClassLoader(),
                new Class[]{
                        NotificationSevice.class
                },
                handler
        );
        proxy.sendEmail("Nouran", "Hii");
        proxy.sendSms("Nouran", "Heloo");
    }
}