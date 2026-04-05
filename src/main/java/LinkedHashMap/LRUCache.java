package LinkedHashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache extends LinkedHashMap<Integer,Integer> {

    private int capacity;
    LRUCache(int capacity)
    {
        super(capacity,0.75f,true);
        this.capacity=capacity;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer,Integer> eldest)
    {
        return size()>capacity;
    }
    public int get(int key)
    {
        if(capacity==0) return -1;
        Integer val=super.get(key);
        if(val ==null) return -1;
        return val;
    }

    public void put(int key , int val)
    {
        if(capacity==0) return;
        super.put(key,val);
    }
}
