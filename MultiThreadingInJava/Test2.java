/*
 * A functional interface has exactly one abstract method.
 * It can be implemented with a normal class, an anonymous class, or a lambda.
 */
interface Student {
  // The method takes a student's name and returns a biography as a String.
  // This is the single abstract method that implementations must define.
  public String getBio(String name);
}


// A named, concrete class that provides one implementation of Student.
class EngineeringStudent implements Student {

  // @Override asks the compiler to verify this method implements Student.getBio().
  @Override
  public String getBio(String name){
    // Build and return a String using the argument passed by the caller.
    return name + " is Engineering Student !";
  }
}



// This commented-out alternative shows an implementation that prints directly.
// It is not compatible with Student as currently declared because getBio returns
// String, while the commented version returns void.
// class EngineeringStudent implements Student {

//   @Override
//   public void getBio(String name){
//     System.out.println(name + " is Engineering Student !");
//   }
// }


public class Test2 {

   // Java starts running this program by invoking the static main method.
   public static void main(String[] args){
    // These commented lines show using the named EngineeringStudent class:
    // create an object, call its method, then display the returned String.
    //   EngineeringStudent engineeringStudent = new EngineeringStudent();
    //   String name = engineeringStudent.getBio("Abdullah");
    //   System.out.println(name);

    // This commented example creates an object of the functional interface
    // and defines its implementing class right here: an anonymous class.
    // Student engineeringStudent2 = new Student() { // <= Anonymous class
    //     @Override 
    //     public String getBio(String name){
    //         return name + " is Engineering Student !";
    //     }
    // };

    // These commented examples express the same Student behavior as lambdas.
    // A lambda provides the implementation of the functional interface's
    // single abstract method, getBio().
    // Student lawStudent = (String name) -> {
    //     return name + " is Engineering Student !";
    // };

    // The parameter type can be inferred from Student.getBio(String name).
//    Student lawStudent = (name) -> {
//         return name + " is Engineering Student !";
//     };

     // This is a lambda implementation of Student.getBio().
     // A block/statement lambda with an explicit return can be shortened to
     // an expression lambda when its body is just the expression to return.
     // The following commented-out version prints and returns nothing, so it
     // would not match getBio(), which must return a String.
    // Student lawStudent = name -> System.out.println(name + " is Engineering Student !");

    // Because the lambda has one parameter, parentheses and its type are optional.
    // The expression after -> is returned as the result of getBio(name).
    Student lawStudent = name -> name + " is Engineering Student !";

    // Call the lambda implementation through the Student reference.
    // This is the active implementation; engineeringStudent2 above is commented out.
    String bio = lawStudent.getBio("Prof Abdullah!");

    // Display the String returned by getBio().
    System.out.println(bio);

   }
}