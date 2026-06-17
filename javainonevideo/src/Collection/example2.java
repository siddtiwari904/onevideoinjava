package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class example2 {
    public static <Itreator> void main(String[] args){
        List<String> li = new ArrayList<>();
        li.add("Raj");
        li.add("Amana");
        li.add("Siddhant");
        li.add("Betu");
        li.add("alok");
        li.add("Sidd");
        for(String emp : li){
            System.out.println("emplaye name is :"+emp);
        }
        Iterator<String> iterator = li.iterator();
        while(iterator.hasNext()){
            String emp = iterator.next();
            int len = emp.length();
            if(len>4){
                iterator.remove();
            }
        }
        System.out.println("final list: "+li);
    }
}
