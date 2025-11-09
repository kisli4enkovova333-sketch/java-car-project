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
}