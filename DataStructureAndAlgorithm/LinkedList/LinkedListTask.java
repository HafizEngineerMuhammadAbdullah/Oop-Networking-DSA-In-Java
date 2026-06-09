import java.util.InputMismatchException;
import java.util.Scanner;

public class LinkedListTask{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
             this.next = null;
        }
    }
    public static void main(String[] args) {
        System.out.println("\n Program to Sort the LinkedList elements and ask the user to perform a 'CRUD(Create(make a newLinkedList),Read,Update(add elements) and Delete(Remove elements from the LinkedList))' opertion:...");
        System.out.println("\n====================================================================================================================================================================================================");
        Scanner scan = new Scanner(System.in);
        int n;
        System.out.println("\n Actions:...");
        System.out.println("\n 1.Create a LinkedList with a sorted elements");
        System.out.println("\n 2.Add new elements to a LinkedList");
        System.out.println("\n 3.Print the elements of LinkedList in a SortedOrder");
        System.out.println("\n \t \t \t \t \t \t \t Select/Choose the Action among the above Actions:...");
         n = scan.nextInt(); 
         while(!(n > 0 && n < 4)){
        try{
           throw new InputMismatchException(); 

        } catch(InputMismatchException e){
            System.out.println("InputMismatchException occur,Please Enter an Integer type number(1-3):...");
            n = scan.nextInt();
        }
    }
    }
}