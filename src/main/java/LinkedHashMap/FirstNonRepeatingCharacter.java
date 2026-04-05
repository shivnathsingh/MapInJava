package LinkedHashMap;
import java.util.LinkedHashMap;
import java.util.Map;


// Here in this class we will take string from user and will return
// 1st non repeating character from string(a-z), if now there we will return symbol ?
public class FirstNonRepeatingCharacter {

    private String str;
    private Map<Character,Integer> map;
    FirstNonRepeatingCharacter(String str)
    {
        this.str=str;
        map=new LinkedHashMap<>();
    }

    public char firstNonRepeatingCharacter()
    {
       for(int i=0;i<str.length();i++)
       {
           map.compute(str.charAt(i),(k,v)->v==null?1:v+1);
       }

//       map.entrySet().forEach(entry->{
//           if(entry.getValue()==1) return entry.getKey();
//       });

        for(Map.Entry<Character,Integer> entry:map.entrySet())
        {
            Character key=entry.getKey();
            Integer val=entry.getValue();
            if(val==1) return key;
        }
        return '?';

    }


}
