// Overwhelmed کا اردو مطلب جذبات سے مغلوب، بے بس، پریشان، یا چھا جانا / غالب آ جانا ہے (جب کوئی کام، ذمہ داری یا جذبات اتنے زیادہ ہوں کہ سنبھالنا مشکل لگے)۔ آپ اسے UrduPoint یا Cambridge Dictionary پر مزید سیاق و سباق کے ساتھ دیکھ سکتے ہیں۔ [1] 

// مثالیں:

// • I feel overwhelmed with work.
// میں کام کے بوجھ تلے دبا ہوا / پریشان محسوس کر رہا ہوں۔
// • She was overwhelmed with joy.
// وہ خوشی سے جذبات میں بہہ گئی / اس پر خوشی کے جذبات غالب آ گئے۔
// • I was overwhelmed by all the support I received.
// مجھے جو تعاون اور محبت ملی، اس نے مجھے جذباتی کر دیا / مجھ پر جذبات غالب آ گئے۔ [1] (https://dictionary.cambridge.org/dictionary/english-urdu/overwhelm)
// کیا آپ اس لفظ کا استعمال کسی خاص جملے یا حالت (مثلاً کام کے دباؤ، خوشی، یا غم) کے مطابق دیکھنا چاہتے ہیں، یا اسی سے ملتے جلتے مترادف الفاظ جاننا چاہتے ہیں؟


// The public class name must match this file's name: LambdaExpression.java.
public class LambdaExpression {

    /*
     * GENERAL LAMBDA SYNTAX
     *
     * A lambda is a concise implementation of the one abstract method in a
     * functional interface (an interface with exactly one abstract method).
     * The target interface tells Java what the parameter and return types are.
     *
     * General form for a single expression:
     *     (parameters) -> expression
     *
     * General form for multiple statements:
     *     (parameters) -> {
     *         statements;
     *         return value; // required if the interface method returns a value
     *     }
     *
     * Examples:
     *
     * Runnable task = () -> System.out.println("Run me");
     *     // Runnable.run() has no parameters and returns void.
     *
     * Consumer<String> showName = name -> System.out.println(name);
     *     // One parameter: its parentheses and type can be omitted when inferred.
     *
     * BiFunction<Integer, Integer, Integer> add =
     *     (first, second) -> first + second;
     *     // Two parameters: parentheses are required; the expression is returned.
     *
     * Function<Integer, Integer> square = number -> {
     *     int result = number * number;
     *     return result;
     * };
     *     // A block body can have several statements and explicitly return a value.
     *
     * When a lambda has one parameter, these are equivalent:
     *     (name) -> name.length()
     *     name -> name.length()
     * The parameter's type is inferred from the target interface in both cases.
     *
     * Lambdas are not standalone functions in Java: Java needs a functional
     * interface target, such as Runnable, to determine the method shape.
     */
    // The JVM starts the program by calling this static entry-point method.
    public static void main(String[] args){

        /*
         * Anonymous class syntax, in general:
         *
         * Type variableName = new Type(constructorArguments) {
         *     // Write the required method implementations here.
         * };
         *
         * For an interface, such as Runnable, there is no constructor call,
         * so the form is:
         *
         * Interface variableName = new Interface() {
         *     @Override
         *     public void requiredMethod() {
         *         // Work performed by this implementation.
         *     }
         * };
         *
         * "new Runnable()" creates an object of a new, unnamed class that
         * implements Runnable. The class body supplies Runnable's run() method.
         * The class has no name because it is declared and instantiated together.
         */

        // Think of it as: “Create an object of a class that implements Runnable,
        // and define that class right here.”
        // The variable type is the interface, while the actual object is an
        // unnamed class that implements that interface.
        Runnable runnable = new Runnable() {// <= Implementation class ka object
            // @Override checks that this method correctly implements Runnable.run().
            @Override
            public void run(){
                // This statement runs when the Runnable's run() method is called.
                System.out.println("Hello World!");
            }
        }; // The semicolon ends the variable assignment (not the class body).


        // This lambda is an alternative implementation of Runnable.
        // The empty parentheses mean run() takes no parameters.
        // Runnable runnableLambda = () -> {
        //    System.out.println("Hello World!"); 
        // }; // Lambda expression

        // A single statement can use expression-body syntax (no braces needed).
        // Parentheses are required around zero parameters, even though parentheses
        // can be omitted for exactly one inferred parameter.
        //  Runnable runnableLambda = () -> System.out.println("Hello World!"); 


        // The next two lines are alternative ways to construct a Thread with a
        // Runnable lambda. They are comments, so neither Thread is created.
        // Thread myThread = new Thread(runnableLambda);
        // Thread myThread = new Thread(() -> System.out.println("Hello World!"));
        // For a multi-statement lambda, put the statements inside braces.
        // Here this creates a Thread object whose task loops ten times, but it
        // does not print anything because the loop body is empty.
        Thread myThread = new Thread(() -> {//implementation class of runnable interface
            for(int i=0; i<10;i++){

            }
        });
        // myThread is not started anywhere below, so its lambda never runs.

        // Lambda expression ko kisi bhi functional interface class ke reference mei daal paogai
        // A lambda can be assigned to a reference of a compatible functional interface.
        // The next line creates another Thread using the anonymous-class Runnable
        // declared above. It is not using the lambda examples that are commented out.
        Thread t1 = new Thread(runnable);

        // Starts t1 as a separate thread. The JVM eventually invokes the Runnable's
        // run() method, which prints "Hello World!". Calling run() directly instead
        // would execute it on main rather than starting a new thread.
        t1.start();
    }
}




// I added the explanation directly to `LambdaExpression.java`, fixed the missing semicolon, and made the thread start so the example runs. It compiles and prints `Hello World!`.

// Here’s the pattern you used:

// ```java
// Runnable runnable = new Runnable() {  // Start defining an unnamed class
//     @Override
//     public void run() {               // Implement Runnable's required method
//         System.out.println("Hello World!");
//     }
// };                                    // Finish the assignment
// ```

// Think of it as: **“Create an object of a class that implements `Runnable`, and define that class right here.”** Because the class has no name and is declared where it’s created, it’s called an *anonymous class*.

// The `@Override` and `run()` lines provide the behavior required by `Runnable`. The final `;` ends the assignment—the braces close the anonymous class body.

// Then:

// ```java
// Thread t1 = new Thread(runnable);
// t1.start();
// ```

// creates a thread with your `Runnable` as its task. Calling `start()` launches the new thread, which then calls `run()`. Calling `runnable.run()` directly would just run it on the current thread.

// You can also define the `Runnable` with a lambda because it has just one abstract method:

// ```java
// Runnable runnable = () -> System.out.println("Hello World!");
// ```

// The anonymous-class version is useful when you want to see the full structure; the lambda is a shorter alternative.


// Interface -> inside Interface declared -> Default/Static/Abstract Method
// Functional Interface is called to those Interface which has a single Abstract method(SAM), no body or program declared inside

// Lambda Function is known as Anonymous Function,it can be derived by removing the access modifier/specifier,return type as well as function name from function definition
// Clear this illustration by following example
// Traditional Function
// public void run(){
//     // code goes here
// }

// Anonymous Function
// () -> {
    //code goes here
// }