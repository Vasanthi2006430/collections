import java.util.HashMap;

public class Hashmap1 {
    public static void main(String[] args) {
        HashMap<Integer,Integer> vasa=new HashMap<>();
        int[] a={6,4,8,6,4,8,1,2};
        for (int i=0;i<a.length;i++){
            int n=a[i];
            if(vasa.containsKey(n)){
                int prev=vasa.get(n);
                vasa.put(n,prev+1);
            }
            else {
                vasa.put(n,1);
            }
        }
        for(int j:vasa.keySet()){
            System.out.println(j+ "->"+ vasa.get(j));
        }
    }
}
