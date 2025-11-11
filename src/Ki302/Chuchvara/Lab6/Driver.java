package Ki302.Chuchvara.Lab6;

import java.util.NoSuchElementException;

/**
 * Клас-драйвер для тестування параметризованого класу {@link Toolbox}.
 * <p>
 * Програма створює один екземпляр {@code Toolbox<Tool>} та розміщує в ньому
 * екземпляри двох різних класів: {@link Hammer} та {@link Screwdriver}.
 *
 * @author Chuchvara
 * @version 1.0
 */
public class Driver {

    /**
     * Головний метод програми.
     *
     * @param args Аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {

        // 1. Створюємо контейнер Toolbox, що може утримувати будь-який Tool
        Toolbox<Tool> myToolbox = new Toolbox<>();

        // 2. Створюємо екземпляри 2-х різних класів
        Tool hammer1 = new Hammer("Молоток-цвяходер", 1.2);
        Tool hammer2 = new Hammer("Кувалда", 5.5);
        Tool driver1 = new Screwdriver("Хрестова викрутка", 0.3, "DniproM");
        Tool driver2 = new Screwdriver("Плоска викрутка", 0.4, "DniproM");

        // 3. Тестуємо метод додавання (Розміщення)
        System.out.println("--- Тестування додавання інструментів ---");
        myToolbox.addTool(hammer1);
        myToolbox.addTool(driver1);
        myToolbox.addTool(hammer2);
        myToolbox.addTool(driver2);

        // 4. Тестуємо метод виведення
        myToolbox.printAllTools();

        // 5. Тестуємо метод пошуку мінімального елементу
        System.out.println("\n--- Тестування пошуку Min (найлегшого) ---");
        try {
            Tool minTool = myToolbox.findMinTool(); // Змінено тут
            System.out.println("Знайдено найлегший інструмент: " + minTool); // Змінено тут
        } catch (NoSuchElementException e) {
            System.err.println(e.getMessage());
        }

        // 6. Тестуємо метод видалення (Виймання)
        System.out.println("\n--- Тестування видалення інструментів ---");
        // Видаляємо існуючий
        myToolbox.removeTool(driver1);
        // Спробуємо видалити неіснуючий (створюємо новий об'єкт для перевірки)
        myToolbox.removeTool(new Hammer("Інший молоток", 1.0));

        // 7. Виводимо фінальний вміст
        myToolbox.printAllTools();

        // 8. Тестуємо метод використання інструментів (поліморфізм)
        System.out.println("\n--- Тестування методу use() ---");
        System.out.println("Використання першого інструменту в коробці:");
        // Ми не можемо викликати myToolbox.items.get(0).use() напряму,
        // але ми можемо отримати об'єкт і викликати його метод.
        // Для демонстрації, просто викличемо методи у наших початкових об'єктів.
        hammer1.use();
        driver2.use();
    }
}