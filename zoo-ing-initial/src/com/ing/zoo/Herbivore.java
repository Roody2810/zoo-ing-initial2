package com.ing.zoo;

public interface Herbivore {
    String getLeavesText();
    void setEatText(String text);

    default void eatLeaves() {
        String text = getLeavesText();
        setEatText(text);
        System.out.println(text);
    }
}
