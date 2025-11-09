import java.util.Arrays;

public class Cache<T> {
    private final T[] items;
    private final int maxSize;
    private int size;
    private int start; 
    private int end;
    @SuppressWarnings("unchecked")
    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Размер кэша должен быть положительным числом");
        }
        this.maxSize = maxSize;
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
    
    public int size() {
        return size;
    }
    public int getMaxSize() {
        return maxSize;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public void clear() {
        for (int i = 0; i < maxSize; i++) {
            items[i] = null;
        }
        size = 0;
        start = 0;
        end = 0;
    }
    private int toPhysicalIndex(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + logicalIndex);
        }
        return (start + logicalIndex) % maxSize;
    }
    private void removeAtLogicalIndex(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) {
            throw new IndexOutOfBoundsException("Invalid logical index: " + logicalIndex);
        }
        
        if (size == 1) {
            items[start] = null;
            start = 0;
            end = 0;
            size = 0;
            return;
        }
        
        
        if (logicalIndex == 0) {
            
            items[start] = null;
            start = (start + 1) % maxSize;
            size--;
        } else if (logicalIndex == size - 1) {
            
            int lastIndex = (end - 1 + maxSize) % maxSize;
            items[lastIndex] = null;
            end = lastIndex;
            size--;
        } else {
            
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
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cache{size=").append(size)
          .append(", maxSize=").append(maxSize)
          .append(", items=[");
        
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(items[toPhysicalIndex(i)]);
        }
        
        sb.append("]}");
        return sb.toString();
    }
    
    public String debugInternalState() {
        StringBuilder sb = new StringBuilder();
        sb.append("CacheInternal{")
          .append("size=").append(size)
          .append(", maxSize=").append(maxSize)
          .append(", start=").append(start)
          .append(", end=").append(end)
          .append(", buffer=[");
        
        for (int i = 0; i < maxSize; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (i == start && i == end) {
                sb.append("S/E:");
            } else if (i == start) {
                sb.append("S:");
            } else if (i == end) {
                sb.append("E:");
            } else {
                sb.append("  ");
            }
            sb.append(items[i]);
        }
        
        sb.append("]}");
        return sb.toString();
    }
}