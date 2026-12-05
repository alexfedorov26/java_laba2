package model;

public abstract class Subscription {
    public static final String TARIFF_ONE_DAY = "OneDay";       // 1 день
    public static final String TARIFF_THREE_DAYS = "ThreeDays"; // 3 дня
    public static final String TARIFF_MORNING = "Morning";      // утренний

    private static final double MIN_PRICE = 100.0;
    private static final int DEFAULT_HOURS = 1;
    private static final int MAX_HOURS = 8;

    private final String name;
    private double basePrice;
    private String tariff;
    private Instructor appliedOption = null;

    public Subscription(String name, double basePrice, String tariff) {
        if (name == null || name.isBlank()) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Название не указано. Установлено \"Без названия\"");
            this.name = "Без названия";
        } else {
            this.name = name;
        }
        setBasePrice(basePrice);
        this.tariff = tariff;
    }

    public Subscription(String name, double basePrice) {
        this(name, basePrice, TARIFF_ONE_DAY);
    }

    /** Коэффициент тарифа: многострочный switch с yield. */
    protected double getTariffCoefficient() {
        String t = (tariff == null) ? "" : tariff;
        return switch (t) {
            case TARIFF_ONE_DAY -> 1.0;
            case TARIFF_THREE_DAYS -> 2.4;
            case TARIFF_MORNING -> 0.8;
            default -> {
                System.out.println("[АДМИН-ЛОГ] Неизвестный тариф \"" + tariff
                        + "\" у ски-пасса \"" + name + "\". Применён коэффициент 1.0");
                yield 1.0;
            }
        };
    }

    /** Абстрактный метод: у каждого типа пасса свои правила расчёта. */
    public abstract double calculateBillingPrice();

    /** Найм инструктора на 1 час (делегирует версии с часами). */
    public double hireInstructor(Instructor instructor) {
        return hireInstructor(instructor, DEFAULT_HOURS);
    }

    /** Найм инструктора на заданное число часов. */
    public double hireInstructor(Instructor instructor, int hours) {
        if (instructor == null) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Инструктор не указан. Возвращена стандартная цена.");
            return calculateBillingPrice();
        }
        if (hours < 1 || hours > MAX_HOURS) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Часов должно быть от 1 до " + MAX_HOURS
                    + " (передано " + hours + "). Возвращена стандартная цена.");
            return calculateBillingPrice();
        }
        this.appliedOption = instructor;
        return round(calculateBillingPrice() + instructor.getHourlyRate() * hours);
    }

    protected static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Базовая цена " + basePrice
                    + " некорректна. Установлена минимальная цена " + MIN_PRICE);
            this.basePrice = MIN_PRICE;
        } else {
            this.basePrice = basePrice;
        }
    }

    public String getTariff() {
        return tariff;
    }

    public Instructor getAppliedOption() {
        return appliedOption;
    }
}
