package com.example.demo.Model;

import java.util.List;

public class Pokemon {

    private String name;
    private int id;
    private int height;
    private int weight;
    private List<String> types;
    private List<String> abilities;
    private String sprite;

    // ✅ REQUIRED no-args constructor
    public Pokemon() {
    }

    // Existing parameterized constructor
    public Pokemon(String name, int id, int height, int weight,
                   List<String> types, List<String> abilities, String sprite) {
        this.name = name;
        this.id = id;
        this.height = height;
        this.weight = weight;
        this.types = types;
        this.abilities = abilities;
        this.sprite = sprite;
    }

    // Getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public List<String> getTypes() { return types; }
    public void setTypes(List<String> types) { this.types = types; }

    public List<String> getAbilities() { return abilities; }
    public void setAbilities(List<String> abilities) { this.abilities = abilities; }

    public String getSprite() { return sprite; }
    public void setSprite(String sprite) { this.sprite = sprite; }

    @Override
    public String toString() {
        return "Pokemon [name=" + name + ", id=" + id +
               ", height=" + height + ", weight=" + weight +
               ", types=" + types + ", abilities=" + abilities +
               ", sprite=" + sprite + "]";
    }
}
