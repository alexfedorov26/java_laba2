package model;

public class CorporateSubscription extends Subscription {
    private final int activeLicensesCount; // количество рабочих мест

    public CorporateSubscription(String name, double basePrice, String tariff, int activeLicensesCount) {
        super(name, basePrice, tariff);
        if (activeLicensesCount < 1) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Количество мест " + activeLicensesCount
                    + " некорректно. Установлено значение 1");
            this.activeLicensesCount = 1;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    @Override
    public double calculateBillingPrice() {
        return round((getBasePrice() * getTariffCoefficient()) * activeLicensesCount);
    }

    /** Корпоративным клиентам опции (инструктор) не предоставляются. */
    @Override
    public double hireInstructor(Instructor instructor, int hours) {
        System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Корпоративным ски-пассам инструктор не предоставляется. "
                + "Возвращена стандартная цена.");
        return calculateBillingPrice();
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }
}
