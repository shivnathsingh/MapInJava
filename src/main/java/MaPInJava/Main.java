package MaPInJava;

public class Main
{




    public static void main(String argd[]) throws Exception
    {
        //  ======= first non repeating character

        /*
        FirstNonRepeatingCharacter firstNonRepeatingCharacter=new FirstNonRepeatingCharacter("abcdabd");
        System.out.println(firstNonRepeatingCharacter.firstNonRepeatingCharacter());
        FirstNonRepeatingCharacter firstNonRepeatingCharacter1=new FirstNonRepeatingCharacter("abcdabdc");
        System.out.println(firstNonRepeatingCharacter1.firstNonRepeatingCharacter());


         */

        // Below code is for access order true/false of linkeHashMap

        /*
        LinkedHashMap<Integer,Integer> mp1=new LinkedHashMap<>(10,0.75f,false);
        LinkedHashMap<Integer,Integer> mp2=new LinkedHashMap<>(10,0.75f,true);

        mp1.put(1,1);
        mp1.put(2,1);
        mp1.put(3,1);

        mp2.put(1,1);
        mp2.put(2,1);
        mp2.put(3,1);

        mp1.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));
        mp2.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));


        mp1.get(1);
        mp1.put(4,1);

        mp2.get(1);
        mp2.put(4,1);

        mp1.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));
        mp2.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));

        mp1.put(3,2);
        mp2.put(3,2);

        mp1.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));
        mp2.entrySet().forEach(entry->System.out.println("entry  "+entry.getKey()+" -> "+entry.getValue()));

         */

        // Below code is to call LRUCache

        //LRUCache cache = new LRUCache(2);

        LRUwithttl cache = new LRUwithttl(5);
//        cache.put(1, 1);
//        cache.put(2, 2);
//        System.out.println(cache.get(1)) ;   //→ returns 1
//        cache.put(3, 3);// → removes key 2
//        System.out.println(cache.get(2)) ;   // → returns -1
//        cache.put(4, 4); //→ removes key 1
//        System.out.println(cache.get(1)) ;  // → returns -1
//        System.out.println(cache.get(3)) ;   // → returns 3
//        System.out.println(cache.get(4)) ;   // → returns 4

        cache.put(1,1);
        cache.put(2,2);
        cache.put(3,3);
        cache.put(4,4);
        cache.put(5,5);

        System.out.println(cache.get(4)) ;
        System.out.println(cache.get(5)) ;
        System.out.println(cache.get(1)) ;
        System.out.println(cache.get(2)) ;
        System.out.println(cache.get(3)) ;

        Thread.sleep(8000);

        System.out.println(cache.get(5)) ;
        System.out.println(cache.get(1)) ;

        Thread.sleep(4000);
        System.out.println(cache.get(4)) ;
        System.out.println(cache.get(5)) ;
        System.out.println(cache.get(1)) ;
        System.out.println(cache.get(2)) ;
        System.out.println(cache.get(3)) ;













    }
}




