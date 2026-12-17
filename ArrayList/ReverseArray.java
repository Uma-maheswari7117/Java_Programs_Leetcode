import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num1 = new ArrayList<>();

        for(int i=0; i<n; i++){
            num1.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=n-1; i>=0; i--){
           res.add(num1.get(i)) ;
        }

        System.out.print(res);
    }
}
