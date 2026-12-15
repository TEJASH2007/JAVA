package Inheritance;

public class SingleLevel {
    public static void main(String args[]){
        Dog d = new Dog("Tommy");
        d.sound();             // Tommy is Making the sound !

        Animal a = d;
        a.sound();             // Tommy is Making the sound !
    }
}

class Animal{
    String name;

    Animal(String name){
        this.name = name;
    }

    void sound(){
        System.out.println( "Animal is making the sound !");
    }
}

class Dog extends Animal{
    String name ;

    Dog(String name){
        super(name);
        this.name = name;
    }

    @Override
    void sound(){
        System.out.println(name + " is Making the sound !");
    }
}
