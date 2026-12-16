import java.util.*;
class Main{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        ArrayList<Integer> nums=new ArrayList<>();
        for(int i=0;i<n;i++){
            nums.add(sc.nextInt());
        }
        for(int i=0;i<n;i++){
            sum=sum+nums.get(i);
        }
        System.out.print(sum);
        
    }
}
