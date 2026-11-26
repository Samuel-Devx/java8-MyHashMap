    package br.samukadev.customhashmap;

    import java.util.Arrays;

    public class MyHashMap <K,V>{

        private Node<K, V>[] buckets = new Node[12];
        private int cont;


        private int getIndex(K key){
            int index = Math.floorMod(key.hashCode(), buckets.length);
            return index;
        }

        public void put(K key, V value){
            int index = getIndex(key);
            if(buckets[index] == null){
                Node<K, V> newNode = new Node<>(key, value);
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
                Node<K,V> newNode = new Node<>(key, value);
                previous.setNodeNext(newNode);
                cont++;

            }
        }

        public V get(K key){
            int index = getIndex(key);
            Node<K, V> current = buckets[index];
                while (current != null) {
                    if (current.getKey().equals(key)) {
                        return current.getValue();
                    }else{
                        current = current.getNodeNext();
                    }
                }
            return null;
        }

        public void remove(K key) {
            int index = getIndex(key);

            Node<K, V> current = buckets[index];
            Node<K, V> previous = null;

            while (current != null) {
                if (current.getKey().equals(key)) {

                    if (previous == null) {
                        buckets[index] = current.getNodeNext();
                    } else {
                        previous.setNodeNext(current.getNodeNext());
                    }

                    cont--;
                    return;
                }

                previous = current;
                current = current.getNodeNext();
            }
        }
        public int size(){
            return cont;
        }
        public boolean isEmpty(){
            return cont == 0;
        }
    }
