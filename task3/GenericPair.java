package task3;
import java.util.*;

public class GenericPair<K, V> implements Map.Entry<K, V>{
    private final K key;
    private V value;

    public GenericPair(K key, V value){
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey(){
        return key;
    }
    @Override
    public V getValue(){
        return value;
    }

    @Override
    public V setValue(V value){
        V old = this.value;
        this.value = value;
        return old;
    }

    @Override
    public String toString() {
        return "Pair{" + "key = " + key + ", value = " + value + '}';
    }
}
