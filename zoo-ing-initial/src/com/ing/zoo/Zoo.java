package com.ing.zoo;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Zoo {
    public static void main(String[] args) {
        Lion lion = new Lion(); lion.name = "henk";
        Hippo hippo = new Hippo(); hippo.name = "elsa";
        Pig pig = new Pig(); pig.name = "dora";
        Tiger tiger = new Tiger(); tiger.name = "wally";
        Zebra zebra = new Zebra(); zebra.name = "marty";
        Otter otter = new Otter(); otter.name = "ottie";
        Crocodile crocodile = new Crocodile(); crocodile.name = "wally gator";
        List<Animal> animals = Arrays.asList(lion, hippo, pig, tiger, zebra, otter, crocodile);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Voer uw command in: ");
        String input = scanner.nextLine().trim();
        if (input.equals("hello")) animals.forEach(Animal::sayHello);
        else if (input.startsWith("hello ")) {
            String name = input.substring(6).trim();
            animals.stream().filter(a -> a.getName().equalsIgnoreCase(name))
                    .findFirst().ifPresent(Animal::sayHello);
        } else if (input.equals("give leaves")) animals.stream()
                .filter(Herbivore.class::isInstance).map(Herbivore.class::cast).forEach(Herbivore::eatLeaves);
        else if (input.equals("give meat")) animals.stream()
                .filter(Carnivore.class::isInstance).map(Carnivore.class::cast).forEach(Carnivore::eatMeat);
        else if (input.equals("perform trick")) animals.stream()
                .filter(Trickster.class::isInstance).map(Trickster.class::cast).forEach(Trickster::performTrick);
        else System.out.println("Unknown command: " + input);
    }
}
