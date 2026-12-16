import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(2,25);
        nums.set(4,50);
        nums.remove(Integer.valueOf(10));
      for(int i=0;i<nums.size();i++){
            System.out.print(nums.get(i)+" ");
      }
          System.out.println(nums.size());
        
    }
}
