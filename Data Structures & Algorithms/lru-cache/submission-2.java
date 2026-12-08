class Node
{
    public int key;
    public int val;
    public Node prev;
    public Node next;

    public Node (int key, int val)
    {
        this.key = key;
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
class LRUCache {
    private HashMap<Integer, Node> cache;
    private Node head;
    private Node tail;
    private int cap;

    public LRUCache(int capacity){
        this.cap = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    private void remove(Node node)
    {
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private void insert(Node node)
    {
        Node lastPrev = this.tail.prev;
        this.tail.prev = node;
        lastPrev.next = node;
        node.next = this.tail;
        node.prev = lastPrev;
    }
    
    public int get(int key) {
        if (cache.containsKey(key))
        {
            Node node = cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key))
        {
            Node node = cache.get(key);
            node.val = value;
            remove(node);
        }

        Node node = new Node(key, value);
        cache.put(key, node);
        insert(node);

        System.out.print(cache.size());
        if (cache.size() > cap)
        {
            System.out.print(this.head.next.val);
            Node rem = this.head.next;
            remove(rem);
            cache.remove(rem.key);
        }
    }
}
