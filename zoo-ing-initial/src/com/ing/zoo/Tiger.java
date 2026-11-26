package com.ing.zoo;

public class Tiger implements Animal, Carnivore, Trickster {
    public String name;
    public String helloText = "rraaarww";
    public String eatText;
    public String trick;

    public Tiger() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getMeatText() { return "nomnomnom oink wubalubadubdub"; }
    public String[] getTricks() { return new String[]{"jumps in tree", "scratches ears"}; }
    public void setEatText(String text) { eatText = text; }
    public void setTrick(String trick) { this.trick = trick; }
}
