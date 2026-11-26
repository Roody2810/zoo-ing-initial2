package com.ing.zoo;

public class Hippo implements Animal, Herbivore {
    public String name;
    public String helloText = "splash";
    public String eatText;

    public Hippo() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getLeavesText() { return "munch munch lovely"; }
    public void setEatText(String text) { eatText = text; }
}
