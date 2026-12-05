package service.impl;

import service.NotificationService;

public class SmsNotification implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        if (recipient == null) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Номер телефона не указан. SMS не отправлено.");
            return;
        }
        // Исправление «на лету»: убираем пробелы, дефисы и скобки
        String phone = recipient.replaceAll("[\\s\\-()]", "");

        if (!(phone.startsWith("+7") || phone.startsWith("8")) || phone.length() < 11) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Некорректный номер: \"" + recipient
                    + "\" (должен начинаться с +7 или 8 и содержать не менее 11 символов). SMS не отправлено.");
            return;
        }
        System.out.println("[SMS] На номер " + phone + " отправлено сообщение: " + message);
    }
}
