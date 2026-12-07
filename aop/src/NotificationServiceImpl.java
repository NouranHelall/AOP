public class NotificationServiceImpl implements NotificationSevice {
    @Override
    public void sendEmail(String to ,String message){
        System.out.println("Sending message to" +  to);
        System.out.println("Message is :" + message);
    }

    @Override
    public void sendSms(String to, String message){
        System.out.println("Sending sms to " + to );
        System.out.println("Sms is : " +message);

    }

}
