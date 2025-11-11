package Ki302.Chuchvara.Lab6;

/**
 * Клас {@code Screwdriver} (Викрутка), що успадковує {@link Tool}.
 *
 * @author Chuchvara
 * @version 1.0
 */
public class Screwdriver extends Tool {

    private String tipType; // Тип наконечника (наприклад, "Phillips", "Flathead")

    /**
     * Конструктор для створення викрутки.
     *
     * @param name    Назва викрутки.
     * @param weight  Вага викрутки.
     * @param tipType Тип наконечника.
     */
    public Screwdriver(String name, double weight, String tipType) {
        super(name, weight);
        this.tipType = tipType;
    }

    /**
     * Реалізація методу використання інструменту.
     */
    @Override
    public void use() {
        System.out.println("Використовуємо " + name + " (" + tipType + ") для закручування гвинтів...");
    }

    /**
     * Перевизначений метод toString для додавання типу наконечника.
     *
     * @return Рядкове представлення викрутки.
     */
    @Override
    public String toString() {
        return String.format("%s, %s (Вага: %.1f кг)", name, tipType, weight);
    }
}