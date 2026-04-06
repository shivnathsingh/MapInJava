package MultipleThreadWithHashmap;

import java.util.HashMap;

public class Task implements Runnable {

    HashMap<Integer,Integer> mp;
    Task(HashMap<Integer,Integer> mp)
    {
        this.mp=mp;
    }
    @Override
    public void run() {
        System.out.println("In run ");
        logic();
        System.out.println("Out run ");
    }

    private void logic()
    {
//        System.out.println("in logic ");
        for(int j=0;j<100;j++)
        {

            for (int i = 0; i < 10; i++) {
                mp.compute(i, (k, v) -> v == null ? 1 : v + 1);
                mp.get(i);
            }
        }
//        System.out.println("in logic ");
        System.out.println("mp size "+mp.size());
    }
}
