class LRUCache {
    class Node {
        int key;
        int value;
        Node next;
        Node prev;
        Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }
    //key to node
    HashMap<Integer, Node> map = new HashMap<>();
    int capacity;
    Node left;
    Node right;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        left = new Node(0,0);
        right = new Node(0,0);
        left.next = right;
        right.prev = left;
    }
    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = null;
        node.prev = null;
    }
    public void insert(Node node){
        right.prev.next = node;
        node.prev = right.prev;
        right.prev = node;
        node.next = right;
    }
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        } else{
            remove(map.get(key));
            insert(map.get(key));
            return map.get(key).value;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            map.get(key).value = value;
            remove(map.get(key));
            insert(map.get(key));
        } else {
            map.put(key,new Node(key, value));
            insert(map.get(key));
            if(map.size()>capacity){
                map.remove(left.next.key);
                remove(left.next);
            }
        }
    }
}
