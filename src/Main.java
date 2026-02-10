import java.util.*;

public class Main {

    public static void main(String[] args) {
        task1_UniqueIntegers();
        task2_CheckMembership();
        task3_SizeEmpty();
        task4_Remove();
        task5_BulkAdd();
        task6_BulkRemove();
        task7_Retain();
        task8_ContainsAll();
        task9_DeduplicateWords();
        task10_CaseInsensitive();
        task11_OfferPeekPoll();
        task12_Stack();
        task13_AddFirstLast();
        task14_OfferReturn();
        task15_PeekVariants();
        task16_PollVariants();
        task17_RemoveOccurrence();
        task18_SizeEmptyDeque();
        task19_Clear();
        task20_Palindrome();
        task21_TaskScheduler();
    }

    // 1. Unique Integers
    static void task1_UniqueIntegers() {

        List<Integer> list = Arrays.asList(1,2,2,3,4,4,5);

        HashSet<Integer> set = new HashSet<>(list);

        System.out.println("1. Unique: " + set);
    }


    // 2. Check Membership
    static void task2_CheckMembership() {

        HashSet<String> users = new HashSet<>();

        users.add("admin");
        users.add("user");
        users.add("guest");

        System.out.println("2. Is admin: " + users.contains("admin"));
        System.out.println("2. Is boss: " + users.contains("boss"));
    }


    // 3. Size & Empty
    static void task3_SizeEmpty() {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);

        System.out.println("3. Size: " + set.size());

        set.clear();

        System.out.println("3. Empty: " + set.isEmpty());
    }


    // 4. Remove Element
    static void task4_Remove() {

        HashSet<String> set = new HashSet<>();

        set.add("John");
        set.add("Alex");
        set.add("Mary");

        boolean result = set.remove("Alex");

        System.out.println("4. Removed: " + result);
        System.out.println("4. Set: " + set);
    }


    // 5. Bulk Add
    static void task5_BulkAdd() {

        HashSet<Integer> A = new HashSet<>(Arrays.asList(1,2));
        HashSet<Integer> B = new HashSet<>(Arrays.asList(3,4));

        A.addAll(B);

        System.out.println("5. addAll: " + A);
    }


    // 6. Bulk Remove
    static void task6_BulkRemove() {

        HashSet<Integer> A = new HashSet<>(Arrays.asList(1,2,3,4));
        HashSet<Integer> B = new HashSet<>(Arrays.asList(3,4));

        A.removeAll(B);

        System.out.println("6. removeAll: " + A);
    }


    // 7. Retain Common
    static void task7_Retain() {

        HashSet<Integer> X = new HashSet<>(Arrays.asList(1,2,3));
        HashSet<Integer> Y = new HashSet<>(Arrays.asList(2,3,4));

        X.retainAll(Y);

        System.out.println("7. retainAll: " + X);
    }


    // 8. Contains All
    static void task8_ContainsAll() {

        HashSet<Integer> A = new HashSet<>(Arrays.asList(1,2,3,4));
        HashSet<Integer> B = new HashSet<>(Arrays.asList(2,3));

        System.out.println("8. Contains: " + A.containsAll(B));
    }


    // 9. Deduplicate Words
    static void task9_DeduplicateWords() {

        String text = "java is fun and java is powerful";

        String[] words = text.split(" ");

        HashSet<String> set = new HashSet<>(Arrays.asList(words));

        System.out.println("9. Unique words: " + set);
    }


    // 10. Case Insensitive
    static void task10_CaseInsensitive() {

        String[] words = {"Apple","apple","APPLE","Banana"};

        HashSet<String> set = new HashSet<>();

        for (String w : words) {
            set.add(w.toLowerCase());
        }

        System.out.println("10. Normalized: " + set);
    }


    // 11. Offer Peek Poll
    static void task11_OfferPeekPoll() {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.offer(1);
        deque.offer(2);
        deque.offer(3);

        System.out.println("11. Peek: " + deque.peek());

        while (!deque.isEmpty()) {
            System.out.println("11. Poll: " + deque.poll());
        }
    }


    // 12. Stack Behavior
    static void task12_Stack() {

        Deque<String> stack = new ArrayDeque<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");

        while (!stack.isEmpty()) {
            System.out.println("12. Pop: " + stack.pop());
        }
    }


    // 13. Add First / Last
    static void task13_AddFirstLast() {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(1);
        deque.addLast(2);
        deque.addFirst(0);

        System.out.println("13. Deque: " + deque);
    }


    // 14. Offer Return Value
    static void task14_OfferReturn() {

        Deque<Integer> deque = new ArrayDeque<>();

        boolean a = deque.offerFirst(10);
        boolean b = deque.offerLast(20);

        System.out.println("14. Result: " + a + " " + b);
        System.out.println(deque);
    }


    // 15. Peek Variants
    static void task15_PeekVariants() {

        Deque<Integer> deque = new ArrayDeque<>();

        System.out.println("15. peek: " + deque.peek());
        System.out.println("15. peekFirst: " + deque.peekFirst());
        System.out.println("15. peekLast: " + deque.peekLast());
    }


    // 16. Poll Variants
    static void task16_PollVariants() {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.add(1);
        deque.add(2);
        deque.add(3);

        System.out.println("16. poll: " + deque.poll());
        System.out.println("16. pollFirst: " + deque.pollFirst());
        System.out.println("16. pollLast: " + deque.pollLast());
    }


    // 17. Remove Occurrence
    static void task17_RemoveOccurrence() {

        Deque<String> deque = new ArrayDeque<>();

        deque.add("a");
        deque.add("b");
        deque.add("c");
        deque.add("b");
        deque.add("a");

        deque.removeFirstOccurrence("b");
        System.out.println("17. After first: " + deque);

        deque.removeLastOccurrence("a");
        System.out.println("17. After last: " + deque);
    }


    // 18. Size & Empty Deque
    static void task18_SizeEmptyDeque() {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.add(5);
        deque.add(6);

        System.out.println("18. Size: " + deque.size());

        deque.clear();

        System.out.println("18. Empty: " + deque.isEmpty());
    }


    // 19. Clear
    static void task19_Clear() {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.add(1);
        deque.add(2);

        deque.clear();

        System.out.println("19. Peek after clear: " + deque.peek());
    }


    // 20. Palindrome
    static void task20_Palindrome() {

        String word = "madam";

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque.add(c);
        }

        boolean ok = true;

        while (deque.size() > 1) {

            if (!deque.pollFirst().equals(deque.pollLast())) {
                ok = false;
                break;
            }
        }

        System.out.println("20. Palindrome: " + ok);
    }


    // 21. Task Scheduler
    static void task21_TaskScheduler() {

        Deque<String> tasks = new ArrayDeque<>();

        addTask(tasks,"Homework",false);
        addTask(tasks,"Exam",true);
        addTask(tasks,"Shopping",false);

        while (!tasks.isEmpty()) {
            processTask(tasks);
        }
    }


    static void addTask(Deque<String> q,String task,boolean high) {

        if (high) q.addFirst(task);
        else q.addLast(task);
    }


    static void processTask(Deque<String> q) {

        System.out.println("21. Processing: " + q.pollFirst());
    }

}