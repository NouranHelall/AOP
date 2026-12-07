public interface NotificationSevice {
    void sendEmail(String to, String message);
    void  sendSms(String to, String message);
}
