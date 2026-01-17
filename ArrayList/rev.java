import java.util.ArrayList;
import java.util.Collections;

public class rev {
    public static void swap(ArrayList<Integer> list , int id ,int id2){
        int temp = list.get(id);
        list.set(id , list.get(id2));
        list.set(id2, temp);
    }
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(4);
        list.add(5);
       
        int id = 1 , id2= 3;

        //System.out.print(list);
       swap(list, id, id2);
       System.out.println(list);

       Collections.sort(list);

       System.out.println(list);

       Collections.sort(list , Collections.reverseOrder());
       System.out.println(list);

    }

}
