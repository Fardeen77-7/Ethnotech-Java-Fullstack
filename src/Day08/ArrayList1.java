package Day08;
import java.util.ArrayList;
public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<String>l=new ArrayList<>(10);
        l.add("Peddi");
        l.add("Orange");
        l.add("RRR");
        for(int i=0;i<l.size();i++)
        {
            System.out.println(l.get(i));
        }
        System.out.println(l.set(1,"Dhruva"));
        System.out.println(l);
        System.out.println(l.remove(2));
        System.out.println(l);
    }
}
