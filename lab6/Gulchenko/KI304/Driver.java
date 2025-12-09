package lab6.Gulchenko.KI304;

/**
 * Клас-драйвер для демонстрації роботи параметризованого двозв’язного списку
 */
public class Driver {
    public static void main(String[] args) {
        DoublyLinkedList<Item> list = new DoublyLinkedList<>();

        list.add(new Book("Java Basics", 350));
        list.add(new Book("Algorithms", 520));
        list.add(new Movie("Inception", 148));
        list.add(new Movie("The Matrix", 136));
        list.add(new Movie("Avatar", 180));

        list.printAll();

        System.out.println("\nMax element:");
        System.out.println(list.findMax());

        list.remove(1);
        list.printAll();
    }
}
