public class ReverseLinkedList {
    class Node{
        Node head;
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
        //addFirst:
        public void addFirst(int data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
      }
      //addLast:
      public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
             head = newNode;
             return;
        }
         Node currNode = head;
         while(currNode.next != null){
            currNode = currNode.next;
         }
          currNode.next = newNode;
      }
      //
      public int ReverseLinkedListUsingThreePointersApproach(){//TC:O(n),SC:O(1).


        Node prevNode = null;
        Node currNode = head;
        Node nextNode = null;
        while(currNode != null){
            nextNode = currNode.next;
            currNode.next = prevNode;//major(main portion)part in Reversing a LinkedList.
            prevNode = currNode;
            currNode = next;
        }
            
      }
        
    }
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Reverse a LinkedList using three Pointers Approach:...");
        System.out.println("\n \t \t \t \t \t \t \t \t====================================================================");
    }
}
