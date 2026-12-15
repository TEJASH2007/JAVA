package InitializerBlocks;

public class ExecutionOrder {
    static{
        System.out.println("Static block of the ExecutionOrder");
    }
    public static void main(String args[]){
        System.out.println("Main");
        Child c = new Child();
    }
}

class Child extends Parent{
    static{
        System.out.println("Static Block of the child");
    }
    {
        System.out.println("Initializer block of the child");
    }
    Child(){
        System.out.println("Constructor of Child");
    }
}
class Parent{
    static{
        System.out.println("Static Block of the parent");
    }
    {
        System.out.println("Initializer block of the parent");
    }
    Parent(){
        System.out.println("Constructor of Parent");
    }
}

// Output : 
// Static block of the ExecutionOrder
// Main
// Static Block of the parent
// Static Block of the child
// Initializer block of the parent
// Constructor of Parent
// Initializer block of the child
// Constructor of Child