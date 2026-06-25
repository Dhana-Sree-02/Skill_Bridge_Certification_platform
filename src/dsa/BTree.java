package dsa;

import java.util.Collection;
import java.util.TreeMap;

public class BTree<K, V> {

    private TreeMap<K, V> map = new TreeMap<>();

    public void insert(K key, V value) {
        map.put(key, value);
    }

    public V search(K key) {
        return map.get(key);
    }

    public Collection<V> values() {
        return map.values();
    }

    public void display() {
        map.forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}