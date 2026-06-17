package Collection;

import java.util.ArrayList;
import java.util.List;

public class aarye {
    public static void main(String[] args){
        int[] arr = new int[5];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 100;
        for(int i = 0; i<5 ; i++){
            System.out.println("element of arrar is: "+arr[i]);
        }

        List<Integer> li = new ArrayList<>();
        System.out.println("size of arralist: "+li.size());
        li.add(10);
        li.add(40);
        li.add(30);
        System.out.println("size of arralist: "+li.size());

    }
}
