package TreeMapInJava;

import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map;

public class TreeMapExample {



    public static void main(String array[])
    {
        TreeMap<Integer,String> map=new TreeMap<>();
        map.put(20,"Shivnath");
        map.put(30,"Rajat");
        map.put(12,"Roshan");
        map.put(25,"Ankur");
        map.put(15,"Rishabh");

        System.out.println(map);


// ======================== Navigational Methods

/*
        int first=map.firstKey();
        int last=map.lastKey();
        int lower=map.lowerKey(20);
        int higher=map.higherKey(20);
        int ceil=map.ceilingKey(20);
        int floor=map.floorKey(20);

        System.out.println("firstkey "+first+" lastkey "+last+" lower "+lower+" higher "+higher+" ceil "+ceil+" floor "+floor);
*/
//     ====================== Entry-Based Navigation  ===================================

/*
        Map.Entry<Integer,String > firstEntry=map.firstEntry();
        Map.Entry<Integer,String > lastEntry=map.lastEntry();
        Map.Entry<Integer,String > lowerEntry=map.lowerEntry(20);
        Map.Entry<Integer,String > higherEntry=map.higherEntry(20);
        Map.Entry<Integer,String > ceilEntry=map.ceilingEntry(20);
        Map.Entry<Integer,String > floorEntry=map.floorEntry(20);
*/
//        System.out.println("firstEntry "+firstEntry+" lastEntry "+lastEntry+" lowerEntry "+lowerEntry+" higherEntry "+higherEntry+" ceilEntry "+ceilEntry+" floorEntry "+floorEntry);


//    ================= Poll Methods (Remove + Return)   ===================
/*
        Map.Entry<Integer,String > poolfirst=map.pollFirstEntry();
        Map.Entry<Integer,String > poollast=map.pollLastEntry();

        System.out.println("pool fist "+poolfirst+" pool last "+poollast);
        System.out.println(map);
*/
//   ========================= SubMap / Range Queries (VERY POWERFUL) ==================


//        Map<Integer,String > submap1=map.subMap(15,25);
//        System.out.println(submap1);
//        Map<Integer,String > submap2=map.subMap(14,26);
//        System.out.println(submap2);
//
//        submap2.put(16,"Rama");
//        Map<Integer,String > submap3=map.subMap(15,25);
//        System.out.println(submap3);

//        System.out.println(map);

//        Map<Integer,String> map4=map.subMap(15,true,26,true);
//        Map<Integer,String> map5=map.subMap(15,false,26,true);
//        Map<Integer,String> map6=map.subMap(15,false,26,false);
//        Map<Integer,String> map7=map.subMap(15,true,26,false);
//
//        System.out.println(map4);
//        System.out.println(map5);
//        System.out.println(map6);
//        System.out.println(map7);

        Map<Integer,String > headmap=map.headMap(25);
        Map<Integer,String> tailmap=map.tailMap(15);
        System.out.println(headmap);
        System.out.println(tailmap);

        Map<Integer,String> headmapinclusive=map.headMap(25,true);
        Map<Integer,String> tailmapinclusive=map.tailMap(15,false);
        System.out.println(headmapinclusive);
        System.out.println(tailmapinclusive);







// ==========================   Descending Views  ===========================

/*
        Set<Integer> keyset=map.keySet();
        System.out.println(keyset);

        Map<Integer,String> descendingmap=map.descendingMap();
        Set<Integer> decendeingketset=map.descendingKeySet();

        System.out.println("Desecing map ");
        System.out.println(descendingmap);
        System.out.println("Descending keySet");
        System.out.println(decendeingketset);
        descendingmap.put(50,"Radhe");
        System.out.println(descendingmap);
        System.out.println(map);
*/





    }

}
