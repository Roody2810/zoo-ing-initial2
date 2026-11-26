package com.ing.zoo;

public class Zebra implements Animal, Herbivore {
    public String name;
    public String helloText = "zebra zebra";
    public String eatText;
    public String trick;

    public Zebra() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getLeavesText() { return "munch munch zank yee bra"; }
    public void setEatText(String text) { eatText = text; }
}
