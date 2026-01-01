import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception{
        Heap<Integer> heap = new Heap<>();
        heap.insert(16);
        heap.insert(14);
        heap.insert(10);
        heap.insert(8);
        heap.insert(7);
        heap.insert(9);
        heap.insert(3);
        heap.insert(2);
        heap.insert(4);

        ArrayList list = heap.heapSort();
        System.out.println(list);
    }
}
