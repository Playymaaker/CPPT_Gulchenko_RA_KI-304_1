package lab6.Gulchenko.KI304;

/** Клас, що представляє фільм */
public class Movie implements Item {
    private String name;
    private int duration;

    public Movie(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    public int getValue() {
        return duration;
    }

    @Override
    public int compareTo(Item other) {
        return Integer.compare(this.getValue(), other.getValue());
    }

    @Override
    public String toString() {
        return "Movie: " + name + " (" + duration + " min)";
    }
}
