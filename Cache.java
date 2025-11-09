import java.util.Arrays;

public class Cache<T> {
    private final T[] items;
    private final int maxSize;
    private int size;
    private int start;
    @SuppressWarnings("unchecked")
    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArguments("Размур кэш должен быть положительным числом")
        }
        this.maxSize = maxSize
        this.items = (T[]) new Object[maxSize];
        this.size = 0;
        this.start = 0;
        this.end = 0;
    }

    public void add(T item) {
            if (item == null) {
                throw new IllegalArgumentException("Элемент не может быть null");
            }
            
            if (size < maxSize) {
        
                items[end] = item;
                end = (end + 1) % maxSize;
                size++;
            } else {
                
                items[end] = item;
                start = (start + 1) % maxSize;
                end = (end + 1) % maxSize;
            }
        }
    private int toPhysicalIndex(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + logicalIndex);
        }
        return (start + logicalIndex) % maxSize;
    }
    public int size() {
        return size;
    }
    public int getMaxSize() {
        return maxSize;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean exists(T item) {
    if (item == null) {
        return false;
    }
    
    for (int i = 0; i < size; i++) {
        int physicalIndex = toPhysicalIndex(i);
        if (item.equals(items[physicalIndex])) {
            return true;
        }
    }
    return false;
}
    public boolean remove(T item) {
        if (item == null || isEmpty()) {
            return false;
        }
        
        
        for (int i = 0; i < size; i++) {
            int physicalIndex = toPhysicalIndex(i);
            if (item.equals(items[physicalIndex])) {
                
                removeAtLogicalIndex(i);
                return true;
            }
        }
        
        return false;
    }

    private void removeAtLogicalIndex(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) {
            throw new IndexOutOfBoundsException("Invalid logical index: " + logicalIndex);
        }
        
        
        for (int i = logicalIndex; i < size - 1; i++) {
            int current = toPhysicalIndex(i);
            int next = toPhysicalIndex(i + 1);
            items[current] = items[next];
        }
        
        
        int lastIndex = toPhysicalIndex(size - 1);
        items[lastIndex] = null;
        size--;
        end = (end - 1 + maxSize) % maxSize;
    }
}
    public T getFirst() {
        if (isEmpty()) {
            return null;
        }
        return items[start];
    }
    public T getLast() {
        if (isEmpty()) {
            return null;
        }
        return items[(end - 1 + maxSize) % maxSize];
    }
    public T getItemByIndex(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) {
            return null;
        }
        return items[toPhysicalIndex(logicalIndex)];
    }