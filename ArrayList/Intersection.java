import java.util.*;
class Main{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> num1=new ArrayList<>();
        ArrayList<Integer> num2=new ArrayList<>();
        for(int i=0;i<n;i++){
            num1.add(sc.nextInt());
        }
        for(int i=0;i<n;i++){
            num2.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<>();
      for(int i=0;i<n;i++){
          if(num1.contains(num2.get(i))){
               res.add(num2.get(i));
          }
      }
        System.out.print(res);
       
    }
}
