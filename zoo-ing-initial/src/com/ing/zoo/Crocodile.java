package com.ing.zoo;

public class Crocodile implements Animal, Carnivore {
    public String name;
    public String helloText = "snap snap";
    public String eatText;

    public Crocodile() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getMeatText() { return "chomp chomp"; }
    public void setEatText(String text) { eatText = text; }
}
