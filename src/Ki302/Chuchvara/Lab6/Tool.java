package Ki302.Chuchvara.Lab6;

/**
 * Абстрактний базовий клас {@code Tool}, що представляє інструмент.
 * <p>
 * Реалізує інтерфейс {@link Comparable}, щоб дозволити порівняння інструментів
 * за їх вагою. Всі інструменти, що успадковують цей клас, можуть бути
 * відсортовані або порівняні.
 *
 * @author Chuchvara
 * @version 1.0
 */
public abstract class Tool implements Comparable<Tool> {

    protected String name;
    protected double weight; // Вага в кг

    /**
     * Конструктор для створення інструменту.
     *
     * @param name   Назва інструменту.
     * @param weight Вага інструменту (в кг).
     */
    public Tool(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    /**
     * Абстрактний метод для опису використання інструменту.
     * Має бути реалізований у підкласах.
     */
    public abstract void use();

    /**
     * Повертає назву інструменту.
     *
     * @return Назва інструменту.
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає вагу інструменту.
     *
     * @return Вага інструменту (в кг).
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Повертає рядкове представлення інструменту.
     *
     * @return Форматований рядок (наприклад, "Молоток (Вага: 1.5 кг)").
     */
    @Override
    public String toString() {
        return String.format("%s (Вага: %.1f кг)", name, weight);
    }

    /**
     * Метод порівняння для реалізації {@link Comparable}.
     * Порівнює цей інструмент з іншим за вагою.
     *
     * @param other Інший інструмент ({@code Tool}) для порівняння.
     * @return 0 якщо вага однакова, 1 якщо вага цього інструменту більша,
     * -1 якщо вага цього інструменту менша.
     */
    @Override
    public int compareTo(Tool other) {
        // Використовуємо Double.compare для безпечного порівняння double
        return Double.compare(this.weight, other.getWeight());
    }
}