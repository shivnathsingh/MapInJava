package MaPInJava;

import java.util.HashMap;

public class LRUwithttl {

    private HashMap<Integer,Node> map;
    private Node head;
    private Node tail;
    Integer capacity;

    LRUwithttl(int capacity)
    {
        this.capacity=capacity;
        map=new HashMap<>();
        head=new Node();
        tail=new Node();
        head.right=tail;
        tail.left=head;
    }


    private void moveAtTail(Node node)
    {

        node.right=tail;
        node.left=tail.left;
        node.expiryTime=System.currentTimeMillis()+10*1000;
        tail.left.right=node;
        tail.left=node;
        return;
    }
    private void deleteFromHead()
    {

        map.remove(head.right.key);
        Node nodeToRemove=head.right;
        head.right=nodeToRemove.right;
        nodeToRemove.right.left=nodeToRemove.left;
        nodeToRemove.left=null;
        nodeToRemove.right=null;
        return ;
    }
    private Node search(int key)
    {
        Node node;
        if(map.containsKey(key))
        {
            node=map.get(key);
            node.left.right=node.right;
            node.right.left=node.left;
            return node;
        }
        return null;
    }
    private void removeExpiredKey()
    {
        Node toRemove=head.right;
        while(toRemove!=tail && toRemove.expiryTime<System.currentTimeMillis())
        {
            System.out.println("removing expired Entry "+toRemove.key);
            deleteFromHead();
            toRemove=head.right;
        }
    }

    public int get(int key)
    {
        if(capacity==0) return -1;
        removeExpiredKey();
        Node node=search(key);
        if(node==null) return -1;
        moveAtTail(node);
        return node.val;
    }



    public void put(int key, int val)
    {
        if(capacity==0) return;
        removeExpiredKey();
        Node node=search(key);
        if(node==null)
        {
            node=new Node(key,val);
        }
        else{
            node.val=val;
        }
        map.put(key,node);
        moveAtTail(node);
        if(map.size()>capacity)
            deleteFromHead();
        return;
    }
}
