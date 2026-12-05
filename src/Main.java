import billing.Billing;
import model.CorporateSubscription;
import model.Instructor;
import model.Subscription;
import model.UserSubscription;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
    public static void main(String[] args) {
        Instructor ivan = new Instructor("Иван", 800.0);

        // --- 1. Billing + SMS, ски-пасс физического лица ---
        System.out.println("--- Оплата №1: физлицо, уведомление по SMS ---");
        Billing smsBilling = new Billing(new SmsNotification());
        Subscription userPass = new UserSubscription("Роза Хутор", 2000.0, Subscription.TARIFF_THREE_DAYS);
        double userPrice = userPass.hireInstructor(ivan, 2);        // 4800 + 800*2
        smsBilling.processPayment(userPass, "+7 999 123-45-67", userPrice);

        // --- 2. Billing + Email, корпоративный ски-пасс на 5 мест ---
        System.out.println("\n--- Оплата №2: компания (5 мест), уведомление по Email ---");
        Billing emailBilling = new Billing(new EmailNotification());
        Subscription corpPass = new CorporateSubscription("Красная Поляна", 1500.0, Subscription.TARIFF_MORNING, 5);
        double corpPrice = corpPass.hireInstructor(ivan);           // инструктор не предоставляется
        emailBilling.processPayment(corpPass, "boss@company.ru", corpPrice);

        // --- 3. Проверки некорректных данных ---
        System.out.println("\n--- Оплата №3: некорректные данные ---");
        Subscription badPass = new UserSubscription("Тест", -50.0, "Gold");   // цена и тариф некорректны
        smsBilling.processPayment(badPass, "12345", badPass.calculateBillingPrice());
        Subscription badCorp = new CorporateSubscription("Тест-Корп", 200.0, Subscription.TARIFF_ONE_DAY, 0);
        emailBilling.processPayment(badCorp, "wrong-email", badCorp.calculateBillingPrice());

        System.out.println();
        Billing.printGlobalStats();
    }
}
