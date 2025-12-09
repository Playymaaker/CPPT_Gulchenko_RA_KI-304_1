package lab6.Gulchenko.KI304;

/** Клас, що представляє книгу */
public class Book implements Item {
    private String title;
    private int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public int getValue() {
        return pages;
    }

    @Override
    public int compareTo(Item other) {
        return Integer.compare(this.getValue(), other.getValue());
    }

    @Override
    public String toString() {
        return "Book: " + title + " (" + pages + " pages)";
    }
}
