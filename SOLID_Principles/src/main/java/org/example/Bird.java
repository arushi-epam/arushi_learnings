package org.example;
//Liskov Substitution principle
public class Bird {
    void eat() {
        System.out.println("Eating");
    }
}

interface FlyingBird {
    void fly();
}

class Sparrow extends Bird implements FlyingBird {
    public void fly() {
        System.out.println("Sparrow flying");
    }
}

class Penguin extends Bird {
    void swim() {
        System.out.println("Penguin swimming");
    }
}
