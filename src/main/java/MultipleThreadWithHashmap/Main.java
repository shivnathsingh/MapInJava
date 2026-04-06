package MultipleThreadWithHashmap;

import javax.swing.plaf.TableHeaderUI;
import java.util.HashMap;

public class Main {

    public static void main(String [] array) throws InterruptedException{


        HashMap<Integer, Integer> mp = new HashMap<>();
        Thread t1=new Thread(new Task(mp));
        Thread t2=new Thread(new Task(mp));
        Thread t3=new Thread(new Task(mp));
        Thread t4=new Thread(new Task(mp));
        Thread t5=new Thread(new Task(mp));
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        t1.join();

        t2.join();

        t3.join();

        t4.join();

        t5.join();
        System.out.println(mp);

    }

}
