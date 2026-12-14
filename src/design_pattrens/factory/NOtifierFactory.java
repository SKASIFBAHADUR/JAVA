package design_pattrens.factory;

public class NOtifierFactory {

    public static Notifier getNotifier(String type){
         if(type == null || type.isBlank()){
             throw new IllegalArgumentException("unsuporrted type");
         }
      return switch (type.toUpperCase()){
            case "EMAIL" -> new EmailNotifier();
            case "SMS" -> new SmsNotifier();
            default -> throw new IllegalArgumentException("unsupported format");
        };
    }
}
