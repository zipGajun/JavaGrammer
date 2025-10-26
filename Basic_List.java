package alogo.Grammer;

import java.util.*;

public class Basic_List {
    public static void main(String[] args) {
        /*
         * Collection 프레임워크에 해당하는 메서드는 매우 자주 쓰인다!
         * Collection 인터페이스는 List, Set, Queue로 크게 3가지 상위 인터페이스로 분류할 수 있다.
         * 그리고 Map의 경우 Collection 인터페이스를 상속받지 않고 있지만 Collection으로 분류된다.
         * 
         * Collection
         * ㄴ List - LinkedList, Stack, Vector, ArrayList
         * ㄴ Set - HashSet, SortedSt - TreeSet
         * Map
         * ㄴ Hashtable
         * ㄴ HashMap
         * ㄴ SortedMap - TreeMap
         */
        
         //! List 인터페이스는 LinkedList, Stack, Vector, ArrayList => 순서 있는 저장 공간의 상위 인터페이스. - 업캐스팅
         List<String> list = new ArrayList<>();
         List<String> list2 = new Stack<>();
         List<String> list3 = new Vector<>();
         List<String> list4 = new LinkedList<>();

         //# 요소 삽입
         list.add("one");

         //# 특정 인덱스에 요소 삽입
         list.add(0, "zero");
         System.out.println(list.toString());

         //# 리스트 병합(추가되는 리스트가 뒤로 감)
         List<String> merge_list = new ArrayList<>();
         merge_list.add("two");
         merge_list.add("three");
         merge_list.add("one");

         //# 리스트 병합 (추가되는 리스트가 뒤로 감)
         list.addAll(merge_list);
         System.out.println(list.toString());

        //# 특정 요소의 첫 번째 인덱스 반환
        System.out.println(list.indexOf("one")); // zero:0, one:1

        //# 특정 요소의 마지막 인덱스 반환
        System.out.println(list.lastIndexOf("one"));

        //# Remove an element at a specific index (by index)
        
        
    }
}
