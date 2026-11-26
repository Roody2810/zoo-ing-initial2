package com.ing.zoo;

public interface Carnivore {
    String getMeatText();
    void setEatText(String text);

    default void eatMeat() {
        String text = getMeatText();
        setEatText(text);
        System.out.println(text);
    }
}
