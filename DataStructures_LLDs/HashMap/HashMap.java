public class HashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOADFACTOR = 0.75f;

    private Node<K, V>[] bucket;
    private int size;
    private float loadFactor;

    @SuppressWarnings("unchecked")
    public HashMap() {
        this.bucket = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        this.size = 0;
        this.loadFactor = DEFAULT_LOADFACTOR;
    }

    @SuppressWarnings("unchecked")
    public HashMap(int size, float loadFactor) {
        this.bucket = (Node<K, V>[]) new Node[size];
        this.size = 0;
        this.loadFactor = loadFactor;
    }

    public V get(K key) {
        int index = hash(key.hashCode());
        Node<K, V> head = bucket[index];

        for (Node<K, V> temp = head; temp != null; temp = temp.next) {
            if (temp.key.equals(key)) {
                return temp.value;
            }
        }
        return null;
    }

    public void put(K key, V value) {
        int index = hash(key.hashCode());
        Node<K, V> head = bucket[index];

        for (Node<K, V> temp = head; temp != null; temp = temp.next) {
            if (temp.key.equals(key)) {
                temp.key = key;
                return;
            }
        }
        bucket[index] = new Node<K, V>(key, value);
        bucket[index].next = head;
        size++;

        if ((float) size / bucket.length > loadFactor) resize();
    }

    public void remove(K key) {
        int index = hash(key.hashCode());
        Node<K, V> curr = bucket[index];
        Node<K, V> prev = null;

        while (curr != null) {
            if (curr.key.equals(key)) {
                if (prev != null) {
                    prev.next = curr.next;
                } else {
                    bucket[index] = curr.next;
                }
                size--;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldBucket = bucket;
        this.bucket = (Node<K, V>[]) new Node[bucket.length * 2];
        this.size = 0;

        for (Node<K, V> head : oldBucket) {
            for (Node<K, V> temp = head; temp != null; temp = temp.next) {
                put(temp.key, temp.value);
            }
        }
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return size == 0;
    }


    private int hash(int key) {
        return ((key % bucket.length) + bucket.length) % bucket.length;
    }

    public class Node<K, V> {
        public K key;
        public V value;
        public Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}