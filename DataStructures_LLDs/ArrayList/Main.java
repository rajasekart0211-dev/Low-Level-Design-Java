public class Main {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        // Initial State
        System.out.println("Initial List: " + list);
        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        // ===========================
        // Add Elements
        // ===========================
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("\nAfter Adding Elements:");
        System.out.println(list);

        // ===========================
        // Add at Index
        // ===========================
        list.add(2, 25);

        System.out.println("\nAfter Inserting 25 at index 2:");
        System.out.println(list);

        // ===========================
        // Get
        // ===========================
        System.out.println("\nElement at index 3: " + list.get(3));

        // ===========================
        // Set
        // ===========================
        Integer old = list.set(1, 200);

        System.out.println("\nReplaced " + old + " with 200:");
        System.out.println(list);

        // ===========================
        // Contains
        // ===========================
        System.out.println("\nContains 25? " + list.contains(25));
        System.out.println("Contains 100? " + list.contains(100));

        // ===========================
        // IndexOf
        // ===========================
        System.out.println("\nIndex of 25: " + list.indexOf(25));
        System.out.println("Last Index of 25: " + list.lastIndexOf(25));

        // ===========================
        // Remove by Index
        // ===========================
        Integer removed = list.remove(2);

        System.out.println("\nRemoved: " + removed);
        System.out.println(list);

        // ===========================
        // Remove by Value
        // ===========================
        boolean removedValue = list.removeByValue(40);

        System.out.println("\nRemoved 40? " + removedValue);
        System.out.println(list);

        // ===========================
        // Resize Test
        // ===========================
        System.out.println("\nAdding many elements...");

        for (int i = 1; i <= 20; i++) {
            list.add(i * 100);
        }

        System.out.println(list);
        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        // ===========================
        // Trim To Size
        // ===========================
        list.trimToSize();

        System.out.println("\nAfter trimToSize()");
        System.out.println("Capacity: " + list.capacity());

        // ===========================
        // Clear
        // ===========================
        list.clear();

        System.out.println("\nAfter clear()");
        System.out.println(list);
        System.out.println("Size: " + list.size());
        System.out.println("Is Empty? " + list.isEmpty());
    }
}