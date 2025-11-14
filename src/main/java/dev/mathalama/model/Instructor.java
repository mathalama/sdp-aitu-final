package dev.mathalama.model;

public class Instructor extends User {

    public Instructor(String id, String name) {
        super(id, name, name.toLowerCase().replace(" ", ".") + "@astanait.edu.kz");
    }
}
