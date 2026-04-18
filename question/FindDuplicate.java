
import java.util.HashSet;
import java.util.Set;

public class FindDuplicate{
    public static void main(String[] args) {
        int arr[]={1,2,3,2,4,1};
        Set<Integer> removeduplicate=new HashSet<>();
        for(int n:arr){
            if(!removeduplicate.add(n)){
                System.out.println("Duplicate: " + n);
            }
        }
    }
}