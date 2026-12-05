package model;

public class Instructor {
    private final String name;
    private double hourlyRate;

    public Instructor(String name, double hourlyRate) {
        this.name = (name == null || name.isBlank()) ? "Без имени" : name;
        setHourlyRate(hourlyRate);
    }

    public String getName() {
        return name;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) {
            System.out.println("[ПРЕДУПРЕЖДЕНИЕ] Ставка " + hourlyRate + " некорректна. Установлено 0.0");
            this.hourlyRate = 0.0;
        } else {
            this.hourlyRate = hourlyRate;
        }
    }
}
