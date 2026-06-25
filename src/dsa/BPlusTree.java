package dsa;

import java.util.Collection;
import java.util.TreeMap;

public class BPlusTree<K, V> {

    private TreeMap<K, V> tree = new TreeMap<>();

    public void insert(K key, V value) {
        tree.put(key, value);
    }

    public V search(K key) {
        return tree.get(key);
    }

    public Collection<V> values() {
        return tree.values();
    }

    public void printAll() {
        tree.forEach((k, v) -> System.out.println(k + " : " + v));
    }
}