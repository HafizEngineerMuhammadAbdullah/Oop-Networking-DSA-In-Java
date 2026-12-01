import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        // declare and create an ArrayList of Integer type.
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        // walk through the list and print each element
        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }
        
        System.out.println();
        // walk through list using for Each loop:
        for (int value : list) {
            System.out.print(value + " ");
        }
        System.out.println();
        if (list.contains(2)) {
            System.out.println("2 is in the list");
        } else {
            System.out.println("2 is not in the list");

        }
        list.remove(1);// remove the element at index 1.
        // walk through list using for Each loop:
        for (int value : list) {
            System.out.print(value + " ");
        }
        System.out.println();
        list.add(2,50);//push the element 50 at index 2.
        //walk through list to print each element contained in the list:
        for(int value : list){
            System.out.print(value + " ");
        }
        System.out.println();
        list.set(2,100);//replace the element to 100 at the position(index) 2.
        //walk through list using for Each loop:
        for(int value : list){
            System.out.print(value + " ");
        }
    }

}
