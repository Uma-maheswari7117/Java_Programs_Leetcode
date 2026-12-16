import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> nums=new ArrayList<>();
        for(int i=0;i<n;i++){
            nums.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<Integer>();
        for(int i=0;i<n;i++){
            if(nums.get(i)!=0){
                res.add(nums.get(i));
            }
        }
        for(int i=0;i<n;i++){
            if(nums.get(i)==0){
                res.add(0);
            }
        }
        System.out.println(res);
    }
}
