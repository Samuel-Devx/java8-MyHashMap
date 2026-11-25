package br.samukadev.customhashmap;

import java.util.Arrays;

public class MyHashMap <K,V>{

    private Node<K, V>[] buckets = new Node[12];
    private int cont;


    private int getIndex(K key){
        int index = Math.floorMod(key.hashCode(), buckets.length);
        return index;
    };

    public void put(K key, V value){
        int index = getIndex(key);
        if(buckets[index] == null){
            Node newNode = new Node(key, value);
            buckets[index] = newNode;
            cont++;
        }else{
            Node<K, V> current = buckets[index];
            Node<K, V> previous = buckets[index];
            while(current != null){
                if(key.equals(current.getKey())){
                    current.setValue(value);
                    return;
                }else{
                    previous = current;
                    current = current.getNodeNext();
                }
            }
            Node<K,V> newNode = new Node(key, value);
            previous.setNodeNext(newNode);
            cont++;

        }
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
