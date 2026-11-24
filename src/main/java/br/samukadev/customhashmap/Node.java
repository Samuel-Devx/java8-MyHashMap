package br.samukadev.customhashmap;

public class Node<K,V> {
    private K key;
    private V value;
    private Node<K,V> nodeNext;

    public Node(K key, V value){
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }
    
    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public Node<K, V> getNodeNext() {
        return nodeNext;
    }

    public void setNodeNext(Node<K, V> nodeNext) {
        this.nodeNext = nodeNext;
    }
}
