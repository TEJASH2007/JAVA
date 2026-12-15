import java.lang.*;


public class ExceptionBasics{
    // Try the below main one time with commented throws 
    // and second time without the throws
    // public static void main(String args[]) /*throws IllegalAccessException */{
    //     throw new IllegalAccessException("I am main");
    // }

    static void throwOne(String s) throws IllegalAccessException{
        if(s == null) {
            throw new IllegalArgumentException("String s must be not null");
        }
    }

    public static void main(String args[]){
        try{
            throwOne(null);
        }catch(IllegalArgumentException e){
            System.out.println("error");
        }catch(IllegalAccessException e){   // comment it one time and check
            System.out.println("Error2");   
        }
    }
    // The above main generate the compilation error because :
    // If the caller calls the some method (remember : always static method can access only the static methods)
    // and that method has explictly written like throws IllegalAccessException  or any className of the error 
    // then the caller must handle that using the try and atleast one catch block must handle that
    // Still the throwOne static method returns the error of the some other error classes
    // But they don't enforces the caller to handle them
    
    // public static void main(String args[]){
    //     // throw new Exception("I am main");
    //     // We can not throw the exceptions from the main directly without the try

    //     int a = 0;
    //     int arr[] = new int[1];

    //     // try{
    //     //     int d = 6/a;
    //     // }catch(ArithmeticException e){
    //     //     System.out.println("Catch Block Inside The Main : " + e);
    //     // }finally{
    //     //     System.out.println("I am finally block of the main");
    //     // }// First catch block executed then finally

    //     a = 1;
    //     // try{
    //     //     int d = 6/a;
    //     //     // throw new ArithmeticException("A Must be > 0");
    //     // }catch(ArithmeticException e){
    //     //     System.out.println("Catch Block Inside The Main : " + e);
    //     // }finally{
    //     //     System.out.println("I am finally block of the main");
    //     // }// finally block executes even if there is no any exception
        
    //     // Throw is useful for below works :
    //     // 1 : to throw the exception explicitly
    //     // 2 : To rethrow the exception

    //     // a = 1;
    //     // try{
    //     //     int d = a/0;
    //     //     arr[2] = 1;
    //     // }catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
    //     //     if(e instanceof ArithmeticException) {
    //     //         System.out.println("1");
    //     //     }else if(e instanceof ArithmeticException) {
    //     //         System.out.println("1");
    //     //     }
    //     // }
    //     //ArrayIndexOutOfBoundsException  ArithmeticException
    //     // The above code is the example of the multi catch 
    //     // in the catch block e is the implictly final means
    //     // We can not change the value of e 
    //     // But we can rethrow the e
    //     // Actually compiler interprets the e with the nearest supertype.
    //     // The nearest common supertype (technically called the least upper bound in Java) of 
    //     // two or more types is the lowest (most specific) shared ancestor that all of them 
    //     // inherit from.
    //     // we can also write the more than 2 exceptions in one catch
    //     // Remember the two or more the exception which we mention in the multi catch
    //     // between them there must be not any kind of the parent child relation

    //     // try{
            
    //     // }catch(Exception e){
    //     //     System.out.println(e);
    //     // }finally{
    //     //     System.out.println("I am finally : I helps to the clean up.");
    //     // }

    //     // Finally is very useful to :
    //     // clean up 
    //     // to restore the context variables and flags variables
    //     // Context variables means userId , name , address ( ... more attributes)
    //     // flags variables means isAuthenticated , isBusy , isRunning (... attributes 
    //     // which indicates the state of the object)

    //     // Observe the TaskRunner Class

    //     // Observe the Order class
    //     // IllegalStateException  is useful to throw the error when the 
    //     // Arguments matches but the method is not the valid state to perform the task

    //     // IllegalArgumentsException is useful when the arguments which are
    //     // passed to the function is not proper
    //     // ex : void fun(String s){}
    //     // here the caller can pass the null value in fun like : fun(null)
    //     // To handle that particular case we need try catch
    //     // fun(String s){
    //     //      try{
    //             //     if(s == null){
    //             //         throw new IllegalArgumentsException();
    //             //     }
    //             // }
    //     // }
    // }
}

class TaskRunner {
    private boolean isRunning = false; // Flag tracking whether work is active

    public void executeTask() {
        if (isRunning) {
            throw new IllegalStateException("Task is already running");
        }

        isRunning = true; // Raise the flag
        try {
            doWork(); // Might throw an exception
        } finally {
            isRunning = false; // Always lower/reset the flag so future runs aren't blocked
        }
    }

    private void doWork() {
        throw new RuntimeException("Unexpected failure");
    }
}
class Order {
    private enum Status { DRAFT, SUBMITTED, CANCELLED }
    private Status status = Status.DRAFT;

    public void submit() {
        if (status != Status.DRAFT) {
            throw new IllegalStateException(
                "Cannot submit order in state: " + status
            );
        }
        status = Status.SUBMITTED;
    }

    public void cancel() {
        if (status == Status.CANCELLED) {
            throw new IllegalStateException("Order is already cancelled");
        }
        status = Status.CANCELLED;
    }
}

// java.lang.Object
//                               │
//                       java.lang.Throwable
//                      ╱                 ╲
//            java.lang.Error         java.lang.Exception
//             ╱           ╲           ╱         │          ╲
// OutOfMemoryError  StackOverflowError  │   IOException   SQLException
//                                       │        │
//                               RuntimeException │
//                                  ╱     │     FileNotFoundException
//                                 ╱      │
//                      NullPointerException   IllegalArgumentException
//                            │                      │
//                      (other NPEs)        NumberFormatException