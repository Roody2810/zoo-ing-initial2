package com.ing.zoo;

public class Pig implements Animal, Herbivore, Carnivore, Trickster {
    public String name;
    public String helloText = "splash";
    public String eatText;
    public String trick;

    public Pig() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getLeavesText() { return "munch munch oink"; }
    public String getMeatText() { return "nomnomnom oink thx"; }
    public String[] getTricks() { return new String[]{"rolls in the mud", "runs in circles"}; }
    public void setEatText(String text) { eatText = text; }
    public void setTrick(String trick) { this.trick = trick; }
}
