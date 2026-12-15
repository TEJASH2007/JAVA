package Inheritance;
// Remark : in below code add method is overladded in child class
//          where sub method is overridden method
public class MethodOverLoading {
    public static void main(String args[]){
        Child c = new Child();
        c.add(2 ,3);   // Parent
        c.add(2,3,4); // Child
    }
}

class Parent{
    int add(int a , int b){
        System.out.println("Parent");
        return a + b;
    }
    int sub(int a , int b){
        System.out.println("Parent");
        return a - b;
    }
}

class Child extends Parent{
    int add(int a , int b , int c){
        System.out.println("Child");
        return a + b + c;
    }
    @Override
    int sub(int a , int b){
        System.out.println("Child");
        return a - b;
    }
}
