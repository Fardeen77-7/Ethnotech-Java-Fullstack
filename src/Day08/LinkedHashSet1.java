package Day08;
import java.util.LinkedHashSet;
public class LinkedHashSet1 {
    public static void main (String[] args){
        LinkedHashSet<String>ls=new LinkedHashSet<>();
        ls.add("Fardeen");
        ls.add("Khan");
        ls.add("James");
        ls.add("Mary");
        ls.add("Fardeen");
        System.out.println(ls);
        ls.remove("Khan");
       System.out.println(ls.contains("Khan"));
        System.out.println(ls);
    }
}
