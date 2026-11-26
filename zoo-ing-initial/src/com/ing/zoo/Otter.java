package com.ing.zoo;

public class Otter implements Animal, Carnivore, Trickster {
    public String name;
    public String helloText = "squeak squeak";
    public String eatText;
    public String trick;

    public Otter() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getMeatText() { return "nom nom fish"; }
    public String[] getTricks() { return new String[]{"juggles a pebble", "spins in the water"}; }
    public void setEatText(String text) { eatText = text; }
    public void setTrick(String trick) { this.trick = trick; }
}
