package Ki302.Chuchvara.Lab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;

/**
 * Параметризований клас {@code Toolbox} (Коробка для інструментів).
 * <p>
 * Цей клас є контейнером, що може зберігати об'єкти, тип яких
 * є підкласом {@link Tool}.
 *
 * @param <T> Тип інструменту, що зберігається. Має успадковувати {@link Tool}.
 * @author Chuchvara
 * @version 1.0
 */
public class Toolbox<T extends Tool> {

    // Внутрішнє сховище для інструментів
    private ArrayList<T> items;

    /**
     * Конструктор для створення порожньої коробки.
     */
    public Toolbox() {
        this.items = new ArrayList<>();
    }

    /**
     * Метод 1: Розміщення елементу (додавання інструменту).
     *
     * @param tool Інструмент типу T, який потрібно додати.
     * @throws IllegalArgumentException якщо інструмент є null.
     */
    public void addTool(T tool) {
        if (tool == null) {
            throw new IllegalArgumentException("Неможливо додати 'null' інструмент.");
        }
        items.add(tool);
        System.out.println("[Додано]: " + tool);
    }

    /**
     * Метод 2: Виймання елементу (видалення інструменту).
     *
     * @param tool Інструмент, який потрібно видалити.
     * @return {@code true} якщо інструмент був знайдений та видалений,
     * {@code false} в іншому випадку.
     */
    public boolean removeTool(T tool) {
        if (tool == null) {
            return false;
        }
        boolean removed = items.remove(tool);
        if (removed) {
            System.out.println("[Видалено]: " + tool);
        } else {
            System.out.println("[Не знайдено]: " + tool);
        }
        return removed;
    }

    /**
     * Метод 3: Пошук мінімального елементу (парний варіант).
     * <p>
     * Знаходить найлегший інструмент у коробці.
     *
     * @return Інструмент (типу T) з мінімальною вагою.
     * @throws NoSuchElementException якщо коробка порожня.
     */
    public T findMinTool() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("Коробка порожня. Неможливо знайти мінімальний елемент.");
        }
        // Оскільки T extends Tool, а Tool реалізує Comparable,
        // ми можемо використовувати Collections.min()
        return Collections.min(items);
    }

    /**
     * Метод 4: Отримання кількості інструментів у коробці.
     *
     * @return Кількість інструментів.
     */
    public int getToolCount() {
        return items.size();
    }

    /**
     * Метод 5 (додатковий): Виведення вмісту коробки.
     */
    public void printAllTools() {
        if (items.isEmpty()) {
            System.out.println("\nКоробка для інструментів порожня.");
            return;
        }
        System.out.println("\n--- Вміст коробки (" + getToolCount() + " шт.) ---");
        for (T tool : items) {
            System.out.println("  -> " + tool.toString());
        }
        System.out.println("------------------------------");
    }
}