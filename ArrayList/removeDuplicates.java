import java.util.*;
class Main{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> nums=new ArrayList<>();
        for(int i=0;i<n;i++){
            nums.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(!res.contains(nums.get(i))){
                res.add(nums.get(i));
            }
        }
        System.out.print(res);
    }
}
