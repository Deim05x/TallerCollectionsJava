import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache<K,V> extends LinkedHashMap<K,V> {
    private int capacidad;

    public LRUCache(int capacidad) {
        super(capacidad, 0.75f, true); // accessOrder = true
        this.capacidad = capacidad;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K,V> eldest) {
        return size() > capacidad;
    }
}

public class CacheDemo {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1,"A"); cache.put(2,"B"); cache.put(3,"C");
        cache.get(1);
        cache.put(4,"D"); // elimina el más antiguo (2)
        System.out.println(cache);
    }
}
