abstract  class Animal{

    String name;
    public Animal(String name){
        this.name=name;
    }

    public void sleep(){
        System.out.println(name+ " is sleeping.");
    }

    public abstract  void makeSound();
}

class Dog extends Animal{
    public Dog(String name){
        super(name);
    }

    @Override
    public void makeSound(){
        System.out.println(name + " woof!");
    }
}

class Cat extends Animal{
    public Cat(String name){
        super(name);
    }

    @Override
    public  void makeSound(){
        System.out.println(name+ " Meov!");
    }
}

class Cow extends Animal{
    public Cow(String name){
        super(name);
    }
    @Override
    public void makeSound(){
        System.out.println(name+ " Moo!");
    }
}
public class AnimalSounds {
    public static void main(String[] args) {

        Animal[] animals={
                new Dog("Salyans"),
                new Cat("Mesi"),
                new Cow("Qizil")
        };

        for(Animal animal:animals){
            animal.makeSound();
            animal.sleep();
        }
    }
}
