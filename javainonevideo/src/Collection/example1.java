package Collection;

import javax.swing.text.html.HTMLDocument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class example1 {
    public static void main(String[] args) {
        List<Integer> li = new ArrayList<>();
        li.add(10);
        li.add(40);
        li.add(30);
        li.add(39);
        li.add(200);
        for(int val : li){
            System.out.println("elemeny of arraylist: "+val);
        }
        Iterator<Integer> iterator = li.iterator();
        while (iterator.hasNext()) {
            int value = iterator.next();
            if (value % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println("final lis : "+li);

    }
}
