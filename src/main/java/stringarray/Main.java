package stringarray;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing SortedStringArray ===\n");
        
        // Создаем массив
        SortedStringArray array = new SortedStringArray(5);
        
        System.out.println("1. Adding strings in random order:");
        array.add("apple");
        array.add("banana");
        array.add("kiwi");
        array.add("strawberry");
        array.add("orange");
        
        System.out.print("   Array contents: ");
        array.printArray();
        
        System.out.println("\n2. Check order (should be by length):");
        for (int i = 0; i < array.size(); i++) {
            System.out.println("   [" + i + "]: \"" + array.get(i) + "\" (length: " + array.get(i).length() + ")");
        }
        
        System.out.println("\n3. Get maximum length string:");
        System.out.println("   Max: \"" + array.getMax() + "\" (length: " + array.getMax().length() + ")");
        
        System.out.println("\n4. Calculate average length:");
        System.out.println("   Average length: " + String.format("%.2f", array.getAverageLength()));
        
        System.out.println("\n5. Test with more elements (resize test):");
        array.add("grape");
        array.add("pineapple");
        array.add("pear");
        
        System.out.print("   After adding more: ");
        array.printArray();
        System.out.println("   New size: " + array.size());
        System.out.println("   New max: \"" + array.getMax() + "\"");
        System.out.println("   New average: " + String.format("%.2f", array.getAverageLength()));
        
        System.out.println("\n6. Test empty array error handling:");
        SortedStringArray emptyArray = new SortedStringArray();
        try {
            emptyArray.getMax();
        } catch (IllegalStateException e) {
            System.out.println("   ✓ Correctly caught: " + e.getMessage());
        }
        
        try {
            emptyArray.getAverageLength();
        } catch (IllegalStateException e) {
            System.out.println("   ✓ Correctly caught: " + e.getMessage());
        }
        
        System.out.println("\n=== All tests completed ===");
    }
}
