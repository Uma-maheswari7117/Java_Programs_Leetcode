import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> num=new ArrayList<>();
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        int tar=sc.nextInt();
        int c=0;
        for(int i=0;i<n;i++){
            if(tar==num.get(i)){
                c++;
            }
        }
        System.out.print(c);
    }
}
