public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== ДЕТАЛЬНОЕ ТЕСТИРОВАНИЕ КЛАССА Cache<T> (без LinkedList) ===\n");
        
        testBasicOperations();
        testOverflowBehavior();
        testSearchAndRemove();
        testEdgeCases();
        testDifferentTypes();
        testInternalState();
        
        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
    
    private static void testBasicOperations() {
        System.out.println("=== ТЕСТ 1: Базовые операции ===");
        
        Cache<Integer> cache = new Cache<>(3);
        System.out.println("Создан кэш с максимальным размером 3");
        System.out.println("Начальное состояние: " + cache);
        System.out.println("Пустой ли кэш: " + cache.isEmpty());
        System.out.println("Размер: " + cache.size());
 
        cache.add(1);
        cache.add(2);
        cache.add(3);
        
        System.out.println("\nПосле добавления 1, 2, 3:");
        System.out.println("Состояние: " + cache);
        System.out.println("Размер: " + cache.size());
        System.out.println("Пустой ли: " + cache.isEmpty());
        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());
 
        System.out.println("\nДоступ по индексу:");
        for (int i = 0; i < cache.size(); i++) {
            System.out.println("Индекс " + i + ": " + cache.getItemByIndex(i));
        }
    }
    
    private static void testOverflowBehavior() {
        System.out.println("\n=== ТЕСТ 2: Поведение при переполнении ===");
        
        Cache<String> cache = new Cache<>(3);
        cache.add("A");
        cache.add("B");
        cache.add("C");
        
        System.out.println("Исходное состояние: " + cache);
        System.out.println("Первый элемент: " + cache.getFirst() + " (ожидается A)");
        System.out.println("Последний элемент: " + cache.getLast() + " (ожидается C)");
        
        System.out.println("Добавляем элемент 'D' (должен вытеснить 'A')");
        cache.add("D");
        
        System.out.println("Новое состояние: " + cache);
        System.out.println("Первый элемент: " + cache.getFirst() + " (ожидается B)");
        System.out.println("Последний элемент: " + cache.getLast() + " (ожидается D)");
 
        cache.add("E");
        System.out.println("\nДобавляем 'E': " + cache);
        System.out.println("Первый элемент: " + cache.getFirst() + " (ожидается C)");
        System.out.println("Последний элемент: " + cache.getLast() + " (ожидается E)");
    }
    
    private static void testSearchAndRemove() {
        System.out.println("\n=== ТЕСТ 3: Поиск и удаление ===");
        
        Cache<Integer> cache = new Cache<>(5);
        cache.add(10);
        cache.add(20);
        cache.add(30);
        cache.add(20); 
        cache.add(40);
        
        System.out.println("Исходный кэш: " + cache);

        System.out.println("exists(20): " + cache.exists(20) + " (ожидается true)");
        System.out.println("exists(99): " + cache.exists(99) + " (ожидается false)");
        System.out.println("exists(null): " + cache.exists(null) + " (ожидается false)");

        System.out.println("remove(20): " + cache.remove(20) + " (удалено первое вхождение)");
        System.out.println("После удаления 20: " + cache);
        System.out.println("exists(20): " + cache.exists(20) + " (все еще есть второе вхождение)");
        
        System.out.println("remove(99): " + cache.remove(99) + " (несуществующий элемент)");
        System.out.println("remove(null): " + cache.remove(null) + " (null элемент)");

        System.out.println("remove(20): " + cache.remove(20) + " (удаляем второе вхождение)");
        System.out.println("После удаления: " + cache);
    }
    
    private static void testEdgeCases() {
        System.out.println("\n=== ТЕСТ 4: Граничные случаи и индексы ===");

        Cache<Integer> smallCache = new Cache<>(1);
        System.out.println("Кэш размером 1: " + smallCache);
        smallCache.add(100);
        System.out.println("После добавления 100: " + smallCache);
        smallCache.add(200);
        System.out.println("После добавления 200: " + smallCache + " (первый элемент вытеснен)");

        Cache<String> emptyCache = new Cache<>(5);
        System.out.println("\nПустой кэш:");
        System.out.println("getFirst(): " + emptyCache.getFirst());
        System.out.println("getLast(): " + emptyCache.getLast());
        System.out.println("getItemByIndex(0): " + emptyCache.getItemByIndex(0));
        System.out.println("exists('test'): " + emptyCache.exists("test"));
        System.out.println("remove('test'): " + emptyCache.remove("test"));

        Cache<Integer> indexCache = new Cache<>(4);
        indexCache.add(1);
        indexCache.add(2);
        indexCache.add(3);
        System.out.println("\nТест доступа по индексу:");
        System.out.println("Кэш: " + indexCache);
        for (int i = 0; i < indexCache.size(); i++) {
            System.out.println("getItemByIndex(" + i + "): " + indexCache.getItemByIndex(i));
        }
        System.out.println("getItemByIndex(-1): " + indexCache.getItemByIndex(-1));
        System.out.println("getItemByIndex(5): " + indexCache.getItemByIndex(5));

        try {
            indexCache.add(null);
            System.out.println("ОШИБКА: добавление null не вызвало исключение!");
        } catch (IllegalArgumentException e) {
            System.out.println("Правильно: добавление null вызвало исключение: " + e.getMessage());
        }
        try {
            new Cache<Integer>(0);
            System.out.println("ОШИБКА: размер 0 не вызвал исключение!");
        } catch (IllegalArgumentException e) {
            System.out.println("Правильно: размер 0 вызвал исключение: " + e.getMessage());
        }
    }
    
    private static void testDifferentTypes() {
        System.out.println("\n=== ТЕСТ 5: Разные типы данных ===");
        
        // Тест со строками
        Cache<String> stringCache = new Cache<>(2);
        stringCache.add("Hello");
        stringCache.add("World");
        System.out.println("Строковый кэш: " + stringCache);
        stringCache.add("Java");
        System.out.println("После добавления 'Java': " + stringCache);
        
        // Тест с Double
        Cache<Double> doubleCache = new Cache<>(3);
        doubleCache.add(1.5);
        doubleCache.add(2.8);
        doubleCache.add(3.14);
        System.out.println("Double кэш: " + doubleCache);
        System.out.println("Первый элемент: " + doubleCache.getFirst());
        System.out.println("Последний элемент: " + doubleCache.getLast());
        
        // Тест очистки
        System.out.println("\nТест очистки:");
        doubleCache.clear();
        System.out.println("После clear(): " + doubleCache);
        System.out.println("Размер: " + doubleCache.size());
        System.out.println("Пустой: " + doubleCache.isEmpty());
    }
    
    private static void testInternalState() {
        System.out.println("\n=== ТЕСТ 6: Внутреннее состояние (для отладки) ===");
        
        Cache<Integer> cache = new Cache<>(4);
        System.out.println("Начальное состояние:");
        System.out.println(cache.debugInternalState());
        
        cache.add(1);
        System.out.println("После добавления 1:");
        System.out.println(cache.debugInternalState());
        
        cache.add(2);
        cache.add(3);
        System.out.println("После добавления 2, 3:");
        System.out.println(cache.debugInternalState());
        
        cache.add(4);
        System.out.println("После добавления 4 (заполнен):");
        System.out.println(cache.debugInternalState());
        
        cache.add(5);
        System.out.println("После добавления 5 (переполнение):");
        System.out.println(cache.debugInternalState());
        
        cache.remove(3);
        System.out.println("После удаления 3:");
        System.out.println(cache.debugInternalState());
    }
}