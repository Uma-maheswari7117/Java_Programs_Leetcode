import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> num=new ArrayList<>();
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        int large=num.get(0);
        int small=num.get(0);
        for(int i=0;i<n;i++){
            if(num.get(i)>large){
                 large=num.get(i);
            }if(num.get(i)<small){
                small=num.get(i);
            }
        }
        
        System.out.print(large-small);
    }
}
