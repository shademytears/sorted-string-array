package stringarray;

public class SortedStringArray {
    private String[] array;
    private int size;
    private int capacity;
    
    // Конструктор с начальной емкостью
    public SortedStringArray(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = initialCapacity;
        this.array = new String[capacity];
        this.size = 0;
    }
    
    // Конструктор по умолчанию
    public SortedStringArray() {
        this(10);
    }
    
    // Метод добавления элемента
    public void add(String element) {
        if (element == null) {
            throw new IllegalArgumentException("Cannot add null element");
        }
        
        // Увеличиваем массив если нужно
        if (size >= capacity) {
            resize();
        }
        
        // Находим позицию для вставки (сохраняем порядок по длине)
        int insertIndex = size;
        for (int i = 0; i < size; i++) {
            if (element.length() < array[i].length()) {
                insertIndex = i;
                break;
            }
        }
        
        // Сдвигаем элементы вправо
        for (int i = size; i > insertIndex; i--) {
            array[i] = array[i - 1];
        }
        
        // Вставляем элемент
        array[insertIndex] = element;
        size++;
    }
    
    // Увеличение массива
    private void resize() {
        capacity *= 2;
        String[] newArray = new String[capacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }
    
    // Возвращает максимальный элемент (по длине)
    public String getMax() {
        if (size == 0) {
            throw new IllegalStateException("Array is empty");
        }
        return array[size - 1]; // последний элемент самый длинный
    }
    
    // Возвращает среднюю длину элементов
    public double getAverageLength() {
        if (size == 0) {
            throw new IllegalStateException("Array is empty");
        }
        
        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }
        
        return (double) totalLength / size;
    }
    
    // Возвращает элемент по индексу
    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return array[index];
    }
    
    // Возвращает текущий размер
    public int size() {
        return size;
    }
    
    // Проверка на пустоту
    public boolean isEmpty() {
        return size == 0;
    }
    
    // Вывод содержимого
    public void printArray() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
