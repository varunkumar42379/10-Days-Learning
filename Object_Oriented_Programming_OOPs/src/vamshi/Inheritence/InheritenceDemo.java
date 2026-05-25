package vamshi.Inheritence;

class Animal {
    void sound() {
        System.out.println("Some generic animal sound");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}
class InheritanceDemo {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();  // inherited from Animal
        dog.bark();
// defined in Dog
    }
}
