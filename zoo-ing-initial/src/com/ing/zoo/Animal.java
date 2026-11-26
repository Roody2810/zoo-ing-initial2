package com.ing.zoo;

public interface Animal {
    String getName();
    String getHelloText();

    default void sayHello() {
        System.out.println(getHelloText());
    }
}
