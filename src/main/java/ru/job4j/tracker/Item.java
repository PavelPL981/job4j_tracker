package ru.job4j.tracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Item {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private int id;
    private String name;
    private LocalDateTime created;

    public Item() {
        this(0, null, LocalDateTime.now());
    }

    public Item(String name) {
        this(0, name, LocalDateTime.now());
    }

    public Item(int id, String name, LocalDateTime time) {
        this.id = id;
        this.name = name;
        this.created = time;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Item{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", created="
                + created.format(FORMATTER)
                + '}';
    }
}