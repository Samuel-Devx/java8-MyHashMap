package br.samukadev.customhashmap;

import java.util.Arrays;

public class MyHashMap <K,V>{

    private Node<K, V>[] buckets = new Node[12];
    private int cont;

    public void put(K key, V value){



    }

    private boolean isequal(K key){
        for(int i = 0; i < buckets.length ; i++){
            Node<K, V> current = buckets[i];
            while (current != null) {
                if (current.getKey().equals(key)) {
                    return true;
                }else{
                   current = current.getNodeNext();
                }
            }
        }
        return false;
    }
    private void load(Node<K,V>[] buckets){
    }


}
