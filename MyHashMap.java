import java.util.*;

public class MyHashMap<K, V> implements MyMap<K, V> {
  private static int DEFAULT_CAPACITY = 4;
  private static float DEFAULT_MAX_LOAD_FACTOR = 0.75f;

  private int capacity;
  private float loadFactorThreshold;
  private int size = 0;

  private LinkedList<Entry<K, V>>[] table;

  public MyHashMap() {
    this(DEFAULT_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
  }

  public MyHashMap(int capacity, float loadFactorThreshold) {
    this.capacity = capacity;
    this.loadFactorThreshold = loadFactorThreshold;
    table = new LinkedList[capacity];
  }

  private int hash(int hashCode) {
    return Math.abs(hashCode) % capacity;
  }

  private int hash(K key) {
    return hash(key.hashCode());
  }

  @Override
  public void clear() {
    size = 0;
    removeEntries();
  }

  private void removeEntries() {
    for (int i = 0; i < capacity; i++) {
      if (table[i] != null) {
        table[i].clear();
      }
    }
  }

  @Override
  public boolean containsKey(K key) {
    return get(key) != null;
  }

  @Override
  public boolean containsValue(V value) {
    for (int i = 0; i < capacity; i++) {
      if (table[i] != null) {
        for (Entry<K, V> entry : table[i]) {
          if (entry.getValue().equals(value)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  @Override
  public Set<Entry<K, V>> entrySet() {
    Set<Entry<K, V>> set = new HashSet<>();
    for (int i = 0; i < capacity; i++) {
      if (table[i] != null) {
        set.addAll(table[i]);
      }
    }
    return set;
  }

  @Override
  public V get(K key) {
    int bucketIndex = hash(key);
    if (table[bucketIndex] != null) {
      for (Entry<K, V> entry : table[bucketIndex]) {
        if (entry.getKey().equals(key)) {
          return entry.getValue();
        }
      }
    }
    return null;
  }

  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  @Override
  public Set<K> keySet() {
    Set<K> set = new HashSet<>();
    for (Entry<K, V> entry : entrySet()) {
      set.add(entry.getKey());
    }
    return set;
  }

  @Override
  public V put(K key, V value) {
    if (get(key) != null) {
      int bucketIndex = hash(key);
      for (Entry<K, V> entry : table[bucketIndex]) {
        if (entry.getKey().equals(key)) {
          V oldValue = entry.getValue();
          entry.value = value;
          return oldValue;
        }
      }
    }

    if (size >= capacity * loadFactorThreshold) {
      rehash();
    }

    int bucketIndex = hash(key);

    if (table[bucketIndex] == null) {
      table[bucketIndex] = new LinkedList<>();
    }

    table[bucketIndex].add(new Entry<>(key, value));
    size++;
    return value;
  }

  private void rehash() {
    Set<Entry<K, V>> set = entrySet();
    capacity *= 2;
    table = new LinkedList[capacity];
    size = 0;

    for (Entry<K, V> entry : set) {
      put(entry.getKey(), entry.getValue());
    }
  }

  @Override
  public void remove(K key) {
    int bucketIndex = hash(key);

    if (table[bucketIndex] != null) {
      Iterator<Entry<K, V>> iterator = table[bucketIndex].iterator();
      while (iterator.hasNext()) {
        Entry<K, V> entry = iterator.next();
        if (entry.getKey().equals(key)) {
          iterator.remove();
          size--;
          return;
        }
      }
    }
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public Set<V> values() {
    Set<V> set = new HashSet<>();
    for (Entry<K, V> entry : entrySet()) {
      set.add(entry.getValue());
    }
    return set;
  }
}