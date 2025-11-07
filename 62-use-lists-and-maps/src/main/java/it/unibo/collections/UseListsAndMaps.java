package it.unibo.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Example class using {@link List} and {@link Map}.
 *
 */
public final class UseListsAndMaps {

    private UseListsAndMaps() {
    }

    /**
     * @param s
     *            unused
     */
    public static void main(final String... s) {
        /*
         * 1) Create a new ArrayList<Integer>, and populate it with the numbers
         * from 1000 (included) to 2000 (excluded).
         */

        var arrayList = new ArrayList<Integer>();
        for (int i = 1000; i < 2000; i++) {
            arrayList.add(i);
        }

        /*
         * 2) Create a new LinkedList<Integer> and, in a single line of code
         * without using any looping construct (for, while), populate it with
         * the same contents of the list of point 1.
         */

        var linkedList = new LinkedList<Integer>();
        linkedList.addAll(arrayList);
        
        /*
         * 3) Using "set" and "get" and "size" methods, swap the first and last
         * element of the first list. You can not use any "magic number".
         * (Suggestion: use a temporary variable)
         */

        var tmp = arrayList.get(0);
        arrayList.set(0, arrayList.get(arrayList.size()-1));
        arrayList.set(arrayList.size()-1, tmp);
        
        /*
         * 4) Using a single for-each, print the contents of the arraylist.
         */

        arrayList.forEach(x -> {
            System.out.println(x.toString());
        });

        /*
         * 5) Measure the performance of inserting new elements in the head of
         * the collection: measure the time required to add 100.000 elements as
         * first element of the collection for both ArrayList and LinkedList,
         * using the previous lists. In order to measure times, use as example
         * TestPerformance.java.
         */


        /*
         * Prepare a variable for measuring time
         */
        long time = System.nanoTime();
        /*
         * Run the benchmark
         */
        for (int i = 0; i < 100000; i++) {
            arrayList.addFirst(i);
        }
        /*
         * Compute the time and print result
         */
        time = System.nanoTime() - time;
        System.out.println("arrayList add took "
                + TimeUnit.NANOSECONDS.toMillis(time)
                + "ms"
        );

        time = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            linkedList.addFirst(i);
        }
        time = System.nanoTime() - time;
        System.out.println("linkedList add took "
                + TimeUnit.NANOSECONDS.toMillis(time)
                + "ms"
        );

        /*
         * 6) Measure the performance of reading 1000 times an element whose
         * position is in the middle of the collection for both ArrayList and
         * LinkedList, using the collections of point 5. In order to measure
         * times, use as example TestPerformance.java.
         */

        var arrayList_middle = arrayList.size()/2;
        var linkedList_middle = linkedList.size()/2;
        
        time = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.get(arrayList_middle);
        }

        time = System.nanoTime() - time;
        System.out.println("arrayList get took "
                + TimeUnit.NANOSECONDS.toMillis(time)
                + "ms"
        );
        
        time = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.get(linkedList_middle);
        }

        time = System.nanoTime() - time;
        System.out.println("linkedList get took "
                + TimeUnit.NANOSECONDS.toMillis(time)
                + "ms"
        );

        /*
         * 7) Build a new Map that associates to each continent's name its
         * population:
         *
         * Africa -> 1,110,635,000
         *
         * Americas -> 972,005,000
         *
         * Antarctica -> 0
         *
         * Asia -> 4,298,723,000
         *
         * Europe -> 742,452,000
         *
         * Oceania -> 38,304,000
         */

        Map<String,Long> map = Map.of(
            "Africa" , 1_110_635_000l,
            "America" , 972_005_000l,
            "Antarctica" , 0l,
            "Asia" , 4_298_723_000l,
            "Europe" , 742_452_000l,
            "Oceania" , 38_304_000l
        );

        /*
         * 8) Compute the population of the world
         */

        long world_poulation = 0l;
        for(var x: map.entrySet()){
            world_poulation = world_poulation + x.getValue();
        }

        System.err.println("World Population: " + world_poulation);
    }
}
