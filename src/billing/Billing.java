package billing;

import model.Subscription;
import service.NotificationService;

/** Manager class: сервисный слой учёта оплат + точка входа. */
public class Billing {
    // Глобальная статистика (общая для всех экземпляров Billing)
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Зависимость имеет тип ИНТЕРФЕЙСА, а не конкретной реализации
    private final NotificationService notificationService;

    // Dependency Injection: реализацию передают «снаружи»
    public Billing(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /** Регистрирует оплату и отправляет чек через внедрённый сервис. */
    public void processPayment(Subscription sub, String contact, double finalPrice) {
        totalOrdersCount++;
        totalRevenue += finalPrice;

        String receipt = String.format("Оплата ски-пасса \"%s\" (тариф %s) на сумму %.2f руб. принята.",
                sub.getName(), sub.getTariff(), finalPrice);
        notificationService.sendNotification(receipt, contact);
    }

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("=================================");
        System.out.println("      ИТОГОВАЯ СТАТИСТИКА");
        System.out.println("=================================");
        System.out.printf("Всего оплаченных заказов: %d%n", totalOrdersCount);
        System.out.printf("Общая выручка:            %.2f руб.%n", totalRevenue);
        System.out.println("=================================");
    }
}
