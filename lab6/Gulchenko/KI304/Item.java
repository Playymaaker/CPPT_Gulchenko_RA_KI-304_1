package lab6.Gulchenko.KI304;

/** Загальний інтерфейс для об'єктів, що можуть порівнюватися між собою */
public interface Item extends Comparable<Item> {
    int getValue();
}
