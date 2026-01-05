package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortTest {

    public static void main(String[] args) {

        List<Integer> integersList = Arrays.asList(8, 5, 3, 2, 10, 4, 1);

        System.out.println("before sorting done "+integersList);

      /*  Isort isort1=(list ->{ Collections.sort(list); } );

        isort1.sortAList(integersList);

        System.out.println("after sorting done "+integersList);*/

        // now in method reference way
        Isort isort=Collections::sort;
        isort.sortAList(integersList);
        System.out.println("after sorting done "+integersList);
    }
}
