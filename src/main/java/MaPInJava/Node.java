package MaPInJava;

class Node
{
    int key;
    int val;
    Node left;
    Node right;
    long expiryTime;

    Node(int key,int val)
    {
        this.key=key;
        this.val=val;
        this.left=null;
        this.right=null;
        this.expiryTime=System.currentTimeMillis() + 100 * 1000;
    }

    Node()
    {
    }
}
