package com.ing.zoo;

import java.util.concurrent.ThreadLocalRandom;

public interface Trickster {
    String[] getTricks();
    void setTrick(String trick);

    default void performTrick() {
        String[] tricks = getTricks();
        String trick = tricks[ThreadLocalRandom.current().nextInt(tricks.length)];
        setTrick(trick);
        System.out.println(trick);
    }
}
