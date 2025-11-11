package Ki302.Chuchvara.Lab6;

/**
 * Клас {@code Hammer} (Молоток), що успадковує {@link Tool}.
 *
 * @author Chuchvara
 * @version 1.0
 */
public class Hammer extends Tool {

    /**
     * Конструктор для створення молотка.
     *
     * @param name   Назва молотка (наприклад, "Молоток-цвяходер").
     * @param weight Вага молотка.
     */
    public Hammer(String name, double weight) {
        super(name, weight);
    }

    /**
     * Реалізація методу використання інструменту.
     */
    @Override
    public void use() {
        System.out.println("Використовуємо " + name + " для забивання цвяхів...");
    }
}