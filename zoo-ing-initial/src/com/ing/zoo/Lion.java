package com.ing.zoo;

public class Lion implements Animal, Carnivore {
    public String name;
    public String helloText = "roooaoaaaaar";
    public String eatText;

    public Lion() {}
    public String getName() { return name; }
    public String getHelloText() { return helloText; }
    public String getMeatText() { return "nomnomnom thx mate"; }
    public void setEatText(String text) { eatText = text; }
}
