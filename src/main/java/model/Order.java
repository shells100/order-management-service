package model;

public class Order {
    private final int id;
    private final String title;

    public Order(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return id + " " + title;
    }
}
