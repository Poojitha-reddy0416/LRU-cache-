
import java.util.HashMap;

public class LRU{
    class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key , int value){
            this.key = key;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }
    int capacity;
    HashMap<Integer, Node> map;
    Node head;
    Node tail;
    LRU(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();
        head = null;
        tail = null;
    }
    void addFirst(Node node){
        node.next = head;
        node.prev = null;
        if(head != null){
            head.prev = node;
        }
        head = node;
        if(tail == null){
            tail = node;
        }
    }
    void removeNode(Node node){
        if(node != head){
            node.prev.next = node.next;
        }else{
            head = node.next;
        }
        if(node != tail){
            node.next.prev = node.prev;
        }else{
            tail = node.prev;
        }
    }
    int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        removeNode(node);
        addFirst(node);
        return node.value;
    }
    void put(int key , int value){
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.value = value;
            removeNode(node);
            addFirst(node);
        }
        else{
            if(map.size() == capacity){
                map.remove(tail.key);
                removeNode(tail);
            }
            Node newNode = new Node(key, value);
            addFirst(newNode);
            map.put(key, newNode);
        }    
            
        
    }
    public static void main(String[] args) {
    LRU cache = new LRU(2);

    cache.put(1, 10);
    cache.put(2, 20);

    System.out.println(cache.get(1)); // 10

    cache.put(3, 30); // removes key 2

    System.out.println(cache.get(2)); // -1
    System.out.println(cache.get(3)); // 30
}

}