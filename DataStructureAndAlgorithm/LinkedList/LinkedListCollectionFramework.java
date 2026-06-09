import java.util.LinkedList;
public class LinkedListCollectionFramework {

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        list.addFirst("a");
        list.addFirst("is");
        System.out.println(list);
        list.add("list");
        list.addFirst("this");
        System.out.println(list);
        System.out.println(list.size());
        for(String i: list){
            System.out.print(i+" -> ");
        }
        System.out.println("null");
        list.removeFirst();
        System.out.println(list);
        list.removeLast();
        System.out.println(list);
        list.remove(0);
    }
    
}
