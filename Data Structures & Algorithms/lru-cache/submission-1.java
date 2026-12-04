// my Idea is that I will be using a hashMap to the key - value pairs 
// And a Queue to track the element that should be get out of the map when we want to add an element and the map size is same capacity
public class DoublyLinkedListNode {
    int key;
    int value;
    DoublyLinkedListNode prev;
    DoublyLinkedListNode next;

    public DoublyLinkedListNode(int key, int value)
    {
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }

}


class LRUCache {

    int capacity;
    Map<Integer, DoublyLinkedListNode> cache;
    DoublyLinkedListNode head;
    DoublyLinkedListNode tail;
    
    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        head = new DoublyLinkedListNode(-1, -1);
        tail = new DoublyLinkedListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) { 
        if(!cache.containsKey(key)) return -1;  
        DoublyLinkedListNode node = cache.get(key);
        node.prev.next = node.next;
        node.next.prev = node.prev;

        tail.prev.next = node;
        node.prev = tail.prev;
        node.next = tail;
        tail.prev = node;
        return cache.get(key).value;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            DoublyLinkedListNode node = cache.get(key);
            node.value = value;
            node.prev.next = node.next;
            node.next.prev = node.prev;

            tail.prev.next = node;
            node.prev = tail.prev;
            node.next = tail;
            tail.prev = node;
        }else{
            DoublyLinkedListNode node = new DoublyLinkedListNode(key, value);
            node.next = tail;
            node.prev = tail.prev;
            tail.prev.next = node;
            tail.prev = node;
            cache.put(key, node);
            if(cache.size() > capacity){
                int nodeKey = head.next.key;
                head.next = head.next.next;
                head.next.prev = head;
                cache.remove(nodeKey);
            }
        }
    }
}
